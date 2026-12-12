package game.player.register

import game.i18n.Messages

import com.mongodb.MongoWriteException
import com.mongodb.client.model.Filters
import com.mongodb.client.model.IndexOptions
import com.mongodb.client.model.Indexes
import com.mongodb.client.model.Updates
import encore.network.transport.Connection
import game.items.EquipmentRequest
import game.items.FIRST_TASK
import game.items.FRAGMENT
import game.items.REQUIRED_FRAGMENTS
import game.items.UseItemRequest
import game.items.KONOHAMARU_TASK
import game.items.REGISTRATION_TASK
import game.items.StarterInventory
import com.mongodb.kotlin.client.coroutine.MongoDatabase
import game.player.character.PlayerInfo
import game.player.character.PlayerProgress
import game.player.common.PlayerKey
import game.protocol.definition.NarutoFanchant
import game.protocol.response.RetInfo
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.serialization.ExperimentalSerializationApi
import org.bson.Document

@OptIn(ExperimentalSerializationApi::class)
class CharacterStore(database: MongoDatabase) {
    private val characters = database.getCollection<Document>("characters")

    suspend fun ensureIndexes() {
        characters.createIndex(Indexes.ascending("server", "normalizedName"), IndexOptions().unique(true))
    }

    private fun id(request: NarutoFanchant<*>) = "${request.serverId}:${request.playerId}"

    suspend fun find(request: NarutoFanchant<*>): PlayerInfo? {
        val key = PlayerKey(request.playerId.toUInt(), 1u, request.serverId.toUInt())
        if (request.playerId == 1) return PlayerInfo.dummy("Kakashi", key)
        val doc = characters.find(Filters.eq("_id", id(request))).firstOrNull() ?: return null
        val progress = PlayerProgress.fromTotal(doc.getInteger("exp", 0).toUInt())
        val category = doc.getInteger("category")
        val ninja = 10000001 + category * 100
        return PlayerInfo.dummy(doc.getString("name"), key).copy(
            roleCategory = category, ninjia = ninja.toUInt(), showNinjaId = ninja,
            fashionNinja = 0, level = progress.level, exp = progress.exp, isGm = 0,
            money = doc.getInteger("money", 0).toLong(), yuanbao = 0u, dianquan = 0u, combatPower = 0u,
            hp = 100u, maxHp = 100u, extraShowInfo = null
        )
    }

    fun session(connection: Connection): NarutoFanchant<*>? =
        connection.get(SESSION_KEY) as? NarutoFanchant<*>

    suspend fun inventory(connection: Connection): StarterInventory? {
        val login = session(connection) ?: return null
        val doc = characters.find(Filters.eq("_id", id(login))).firstOrNull() ?: return null
        val completed = buildList {
            if (doc.getBoolean("openingClaimed", false)) add(FIRST_TASK.toUInt())
            if (doc.getBoolean("registrationClaimed", false)) add(REGISTRATION_TASK.toUInt())
        }
        return StarterInventory(
            iron = doc.getInteger("iron", 0),
            sequences = doc.getList("goggles", Long::class.javaObjectType, emptyList()),
            equipped = doc.getLong("equipped") ?: 0L,
            fragments = doc.getInteger("fragments", 0),
            recruited = doc.getBoolean("starterRecruited", false),
            completed = completed,
            accepted = if (completed.lastOrNull() == REGISTRATION_TASK.toUInt()) {
                doc.getBoolean("konohamaruAccepted", false)
            } else doc.getBoolean("registrationAccepted", false)
        )
    }

    suspend fun claimOpening(connection: Connection): Boolean {
        val login = session(connection) ?: return false
        val filter = Filters.and(Filters.eq("_id", id(login)), Filters.ne("openingClaimed", true))
        val reward = Updates.combine(
            Updates.set("openingClaimed", true), Updates.inc("iron", 1),
            Updates.set("goggles", listOf(1L, 2L)), Updates.set("equipped", 0L),
            Updates.inc("money", 1500), Updates.inc("exp", 3300)
        )
        return characters.updateOne(filter, reward).modifiedCount == 1L
    }

    suspend fun claimRegistration(connection: Connection): Boolean {
        val login = session(connection) ?: return false
        val filter = Filters.and(
            Filters.eq("_id", id(login)), Filters.eq("registrationAccepted", true),
            Filters.ne("registrationClaimed", true)
        )
        val reward = Updates.combine(
            Updates.set("registrationClaimed", true), Updates.inc("fragments", 5),
            Updates.inc("money", 1500), Updates.inc("exp", 4000)
        )
        return characters.updateOne(filter, reward).modifiedCount == 1L
    }

    suspend fun acceptTask(connection: Connection, taskId: Int): Boolean {
        val login = session(connection) ?: return false
        val profile = Filters.eq("_id", id(login))
        val result = when (taskId) {
            REGISTRATION_TASK -> characters.updateOne(
                Filters.and(profile, Filters.eq("openingClaimed", true), Filters.ne("registrationClaimed", true)),
                Updates.set("registrationAccepted", true)
            )
            KONOHAMARU_TASK -> characters.updateOne(
                Filters.and(profile, Filters.eq("registrationClaimed", true)),
                Updates.set("konohamaruAccepted", true)
            )
            else -> return false
        }
        return result.matchedCount == 1L
    }

    suspend fun recruit(connection: Connection, request: UseItemRequest): Boolean {
        val login = session(connection) ?: return false
        val item = request.items.singleOrNull() ?: return false
        if (item.itemId != FRAGMENT || item.num != 1u) return false
        val filter = Filters.and(
            Filters.eq("_id", id(login)), Filters.ne("starterRecruited", true),
            Filters.gte("fragments", REQUIRED_FRAGMENTS)
        )
        val changes = Updates.combine(
            Updates.inc("fragments", -REQUIRED_FRAGMENTS), Updates.set("starterRecruited", true)
        )
        return characters.updateOne(filter, changes).modifiedCount == 1L
    }

    suspend fun equip(connection: Connection, request: EquipmentRequest): Boolean {
        val login = session(connection) ?: return false
        if (request.ninjaSeq != 0u) return false
        val sequence = when (request.cmdId) {
            0, 1 -> request.equipmentSequence.singleOrNull()?.toLong() ?: return false
            2, 3 -> 1L
            else -> return false
        }
        val filters = mutableListOf(Filters.eq("_id", id(login)), Filters.eq("goggles", sequence))
        if (request.cmdId == 1) filters.add(Filters.eq("equipped", sequence))
        val worn = if (request.cmdId == 1) 0L else sequence
        return characters.updateOne(Filters.and(filters), Updates.set("equipped", worn)).matchedCount == 1L
    }

    suspend fun register(request: NarutoFanchant<RegisterRequest>): RetInfo {
        val name = request.payload.name.trim()
        val category = request.payload.roleCategory
        if (request.playerId <= 1 || category !in 1..5 || name.length !in 1..32 ||
            name.any { it.isISOControl() } || name.equals("Kakashi", ignoreCase = true)
        ) return RetInfo(-1, Messages.InvalidCharacterOrName)

        val profile = Document("_id", id(request))
            .append("server", request.serverId)
            .append("name", name)
            .append("normalizedName", name.lowercase())
            .append("category", category)
        try {
            characters.insertOne(profile)
        } catch (error: MongoWriteException) {
            if (error.code != 11000) throw error
            // A lost reply may cause the client to repeat a successful registration.
            val saved = characters.find(Filters.eq("_id", id(request))).firstOrNull()
            if (saved?.getString("name") != name || saved.getInteger("category") != category) {
                return RetInfo(-1, Messages.CharacterOrNameExists)
            }
        }
        return RetInfo(0, "")
    }

    companion object {
        const val SESSION_KEY = "currentCharacter"
    }
}
