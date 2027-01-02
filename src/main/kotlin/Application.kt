import bootstrap.*
import com.mongodb.ConnectionString
import com.mongodb.MongoClientSettings
import com.mongodb.kotlin.client.coroutine.MongoClient
import com.mongodb.kotlin.client.coroutine.MongoDatabase
import encore.EncoreIdentity
import encore.EncoreIdentity.celebrate
import encore.backstage.BackstageRoutes
import encore.backstage.command.ExampleCommand
import encore.backstage.command.core.*
import encore.definition.GameReference
import encore.definition.PlainDataSource
import encore.fancam.Fancam
import encore.fancam.Tags
import encore.fancam.formatter.colorizeSegmentFg
import encore.fancam.impl.OfficialFancam
import encore.network.lifecycle.PlayerLifecycle
import encore.network.stage.GameStage
import encore.network.stage.GameStageInitContext
import encore.network.stage.Stage
import encore.network.transport.UndeterminedIdentity
import encore.route.guard.DefaultSecurity
import encore.subunit.scope.PlayerScope
import encore.subunit.scope.ServerScope
import encore.time.TimeCenter
import encore.time.source.SystemTimeSource
import encore.venue.Venue
import game.GameIdentity
import game.Globals
import game.activities.GetActivityMainUIHandler
import game.activities.OpenActivityHubHandler
import game.activities.dayActivity.GetDayActivityInfoHandler
import game.activities.signIn.SignInGetInfoHandler
import game.activities.wishingLantern.WishingLightQueryHandler
import game.assets.common.ClientAssets
import game.assets.format.XmlDataSource
import game.assets.versioning.VersionMapLoader
import game.battle.FightReconnectQueryHandler
import game.core.context.RealContextFactory
import game.core.context.ServerContext
import game.core.mongo.RuntimeMongoCollections
import game.core.routes.GameRoutes
import game.core.routes.fileRoutes
import game.devtools.ToolsRoute
import game.dungeon.GetDungeonListHandler
import game.dungeon.GetRaidsStateHandler
import game.dungeon.befall.BefallQueryHandler
import game.expedition.ExpeditionOpenUIHandler
import game.gdpr.GetRoleHandler
import game.gdpr.ReportGDPRCheckHandler
import game.health.PlayerHeartBeatHandler
import game.i18n.Messages
import game.items.GetItemListHandler
import game.ninjaExam.GetExamInfoHandler
import game.others.PingHandler
import game.player.bath.BathQueryHandler
import game.player.character.GetPlayerInfoHandler
import game.player.character.progress.GetPromoteInfoHandler
import game.player.formation.ChooseFormationHandler
import game.player.friend.GetBlackListHandler
import game.player.friend.GetFriendListHandler
import game.player.honor.GetTitleListHandler
import game.player.honor.HonorSettingHandler
import game.player.login.GameLoginHandler
import game.player.ninja.GetNinjaInfoHandler
import game.player.ninja.GetNinjaPackageHandler
import game.player.ninja.GetNinjaStorageHandler
import game.player.ninja.GetNinjaTroopHandler
import game.player.ninja.tactics.TacticQueryInfoHandler
import game.player.ninja.tactics.WolfTacticGetInfoHandler
import game.player.register.RecommendRoleNameHandler
import game.player.register.RegisterHandler
import game.player.view.*
import game.player.view.movement.MoveHandler
import game.player.vip.GetVIPInfoHandler
import game.protocol.NarutoFallbackHandler
import game.protocol.definition.NarutoFanchantGuide
import game.protocol.definition.readNarutoFrame
import game.startup.login.LoginHandler
import game.startup.others.GetEncryptListHandler
import game.tasks.GetCompleteTaskIdListHandler
import game.tasks.GetTaskInfoHandler
import game.telemetry.SysReportHandler
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.routing.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.modules.SerializersModule
import org.bson.Document
import java.io.File
import java.time.LocalDate
import java.time.ZoneId
import java.util.concurrent.ConcurrentHashMap

var runningSince: Long = 0
val SystemTimezone: ZoneId = ZoneId.systemDefault()

/**
 * Application entry point, includes Ktor and framework
 * configuration, startup, and other setup.
 */
fun main() = runBlocking {
    // read ENV and variables
    Venue.prepare()

    // override Ktor dev mode with the framework custom config
    System.setProperty("io.ktor.development", Venue.encore.devMode.toString())

    // install system time
    TimeCenter.update(source = SystemTimeSource())

    // configure fancam (logger)
    val fancam = OfficialFancam(Venue.encore.fancam)
    Fancam.initialize(fancam)
    if (Venue.encore.devMode) {
        Fancam.info(Tags.Startup) {
            "Running server on ${colorizeSegmentFg(33, "development mode")} (developmentMode=true)"
        }
    } else {
        Fancam.info(Tags.Startup) {
            "Running server on ${colorizeSegmentFg(130, "production mode")} (developmentMode=false)"
        }
    }

    // configure security
    val bannedAddresses = mutableSetOf<String>()
    val security = DefaultSecurity(bannedAddresses, TimeCenter.source)
    val mongoDatabase = configureDatabase()

    // creates a coroutine scope for the app
    val appScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    val serverSubunitScope = ServerScope

    // create server context
    val serverContext = RealContextFactory(RuntimeMongoCollections, mongoDatabase)
        .serverContext(appScope, serverSubunitScope)

    // ephemeral token storage for /backstage entry
    val backstageToken = ConcurrentHashMap<String, Long>()

    // launch Ktor web server
    embeddedServer(
        factory = Netty,
        host = Venue.encore.server.host,
        port = Venue.encore.server.port,
        watchPaths = listOf("classes")
    ) {
        setupKtor(
            module = SerializersModule { },
            security = security
        )

        // install routes
        routing {
            fileRoutes()
            with(BackstageRoutes(serverContext, backstageToken)) { install() }
            with(GameRoutes()) { install() }
            if (Venue.encore.devMode) {
                with(ToolsRoute()) { install() }
            }
        }
    }.start()

    // initialize fancam's ws manager
    fancam.wsManager = serverContext.webSocketManager

    // initialize GameReference and register definitions
    gameReference()

    // create admin account
    if (Venue.encore.adminEnabled) {
        serverContext.subunits.creation.createAdmin(Globals, alwaysRecreate = false)
    }

    // register handlers for WebSocket
    websocketHandlers(serverContext)

    // register commands
    commandHandlers(fancam, serverContext)

    // log startup
    logStartupInformation()

    // initialize game server
    val gameStage = GameStage(
        host = Venue.encore.server.host,
        port = Venue.encore.server.socketPort,
        readFrame = ::readNarutoFrame
    ) {
        lifecycleHooks()
        fanchantGuides()
        handlers(serverContext)
    }

    val servers = buildList<Stage> {
        add(gameStage)
    }

    // initialize and start all the serverr
    servers.forEach { server ->
        server.initialize(appScope, serverContext)
        server.start()
    }

    // starts accepting terminal input
    acceptsTerminalInput(appScope, backstageToken)

    // prints encore banner
    println(EncoreIdentity.banner(GameIdentity))
    celebrate(LocalDate.now(SystemTimezone))
    runningSince = TimeCenter.now()

    ClientAssets.checkAssets()

    val languageCode = Venue.custom.version.substringBefore("_")
    when (languageCode) {
        "EN" -> Messages.init(File("translation/english.txt"))
        "SP" -> Messages.init(File("translation/spanish.txt"))
    }

    // install shutdown hook
    shutdownHook(appScope, serverSubunitScope, serverContext.subunits, servers)
}

suspend fun configureDatabase(): MongoDatabase {
    val mongoc = MongoClient.create(
        MongoClientSettings.builder()
            .applyConnectionString(ConnectionString(Venue.encore.database.dbUrl))
            .codecRegistry(CodecRegistry)
            .build()
    )
    val testDb = mongoc.getDatabase("admin")
    val commandResult = testDb.runCommand(Document("ping", 1))
    Fancam.info(Tags.Startup) { "MongoDB connection successful: $commandResult" }
    val db = mongoc.getDatabase(Venue.encore.database.dbName)
        .withCodecRegistry(CodecRegistry)
    return db
}

fun websocketHandlers(serverContext: ServerContext) {
    with(serverContext.webSocketManager) {
        // registerHandler()
    }
}

fun commandHandlers(fancam: OfficialFancam, serverContext: ServerContext) {
    with(serverContext.commandDispatcher) {
        register(ExampleCommand())
        register(GetLogsCommand(fancam))
        register(GetRuntimeInfoCommand())
        register(MemoryStatsCommand())
        register(ShutdownCommand())
        register(GetVenueCommand())
        register(ServerTimeCommand())
        register(ListSessionCommand())
        register(VerifySessionCommand())
        register(ListWebSocketClientCommand())
        register(ListOnlineCommand())
        register(GetOnlineCommand())
        register(ListActsCommand())
        register(GetActsCommand())
        register(StopActsCommand())
        register(GetEasyStorageItemCommand())
        register(PeekEasyStorageCommand())
        register(ClearSessionCommand())
    }
}

fun gameReference() {
    GameReference.initialize {
        add(PlainDataSource(ClientAssets.resourceCfg.path), VersionMapLoader())
        add(
            XmlDataSource("config/role/npc/scene/client_export_conf/PortalConfig.xml"),
            ScenePortalLoader()
        )
    }
}

fun GameStageInitContext.lifecycleHooks() {
    // register player lifecycle hooks...

    hook(PlayerLifecycle.OnIdentified, "On identified") { serverContext, connection ->
        // right after LoginHandler
        serverContext.subunits.presence.markOnline(connection.playerId, connection)
    }

    hook(PlayerLifecycle.OnReceive, "Update activity (PING)") { serverContext, connection ->
        // onReceive is only fired during PING, which mean player is already identified
        serverContext.subunits.presence.updateLastActivity(connection.playerId)
    }

    hook(PlayerLifecycle.OnDisconnect, "Player cleanup") { serverContext, connection ->
        // Only perform cleanup if playerId is set (player was authenticated)
        val pid = connection.playerId
        if (pid != UndeterminedIdentity) {
            serverContext.subunits.presence.markOffline(pid)
            // TODO implement registration and account before updating last activity
            // serverContext.subunits.account.updateLastActivity(pid, TimeCenter.now())
            serverContext.contextRegistry.getContext(pid)
                ?.subunits
                ?.disband(PlayerScope(pid))
            serverContext.contextRegistry.removeContext(pid)
        }
    }
}

fun GameStageInitContext.fanchantGuides() {
    // register fanchant guides...

    guide(NarutoFanchantGuide())
}

@OptIn(ExperimentalSerializationApi::class)
fun GameStageInitContext.handlers(serverContext: ServerContext) {
    // register handlers

    handler(LoginHandler(serverContext))
    handler(NarutoFallbackHandler())
    handler(GetEncryptListHandler())
    handler(SysReportHandler())
    handler(ReportGDPRCheckHandler())
    handler(GetRoleHandler())
    handler(RecommendRoleNameHandler())
    handler(RegisterHandler())
    handler(HonorSettingHandler())
    handler(PlayerHeartBeatHandler())
    handler(GameLoginHandler(serverContext))
    handler(GetPlayerInfoHandler())
    handler(WishingLightQueryHandler())
    handler(GetActivityMainUIHandler())
    handler(OpenActivityHubHandler())
    handler(GetItemListHandler())
    handler(GetVIPInfoHandler())
    handler(GetRaidsStateHandler())
    handler(GetTaskInfoHandler())
    handler(GetDayActivityInfoHandler())
    handler(GetFriendListHandler())
    handler(PingHandler(serverContext))
    handler(GetPlayerViewListHandler())
    handler(GetNpcLocationHandler())
    handler(ChangeSceneHandler())
    handler(GetSceneTeleportInfoHandler())
    handler(UseSceneTeleportHandler())
    handler(GohomeHandler())
    handler(GetCompleteTaskIdListHandler())
    handler(FightReconnectQueryHandler())
    handler(GetDungeonListHandler())
    handler(GetBlackListHandler())
    handler(MoveHandler())
    handler(BathQueryHandler())
    handler(SignInGetInfoHandler())
    handler(BefallQueryHandler())
    handler(ExpeditionOpenUIHandler())
    handler(GetExamInfoHandler())
    handler(GetNinjaPackageHandler())
    handler(GetTitleListHandler())
    handler(GetPromoteInfoHandler())
    handler(ChooseFormationHandler())
    handler(TacticQueryInfoHandler())
    handler(WolfTacticGetInfoHandler())
    handler(GetNinjaTroopHandler())
    handler(GetNinjaStorageHandler())
    handler(GetNinjaInfoHandler())
}
