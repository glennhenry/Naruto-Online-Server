package game.activities

import encore.network.handler.FanchantHandler
import encore.network.handler.HandlerContext
import game.player.character.HudInfo
import game.player.character.HudMessageType
import game.player.character.HudNotify
import game.player.character.HudType
import game.protocol.definition.NarutoFanchant
import game.protocol.definition.ProtocolCmd
import game.protocol.definition.cmdtype
import game.protocol.response.PacketSerialKey
import game.protocol.response.response
import game.protocol.response.serial

class GetActivityMainUIHandler : FanchantHandler<NarutoFanchant<*>> {
    override val fanchantType: String = cmdtype(ProtocolCmd.CMD_ACTIVITY_HUB_GET_MAIN_UI)

    override suspend fun handle(ctx: HandlerContext<NarutoFanchant<*>>) = with(ctx) {
        connection.write(
            response(
                GetActivityMainUIResponse(
                    timingActivityInfo = ActivityHubTimingInfo.dummy(),
                    dailyActivityList = DailyActivityInfo.dummy()
                ), fanchant
            )
        )

        connection.write(
            response(
                payload = HudNotify(
                    type = HudMessageType.PROTO_HUD_MESSAGE_TYPE_ALL,
                    hudList = hudList(),
                    unopenedList = unopenedList()
                ),
                command = ProtocolCmd.CMD_ZONE_HUD_OPEN,
                serial = connection.serial(),
            )
        )
    }

    // all HUD level is based on real game
    // only includes HUD that exists currently in the real game, version 9.64 build 300
    private fun hudList(): List<HudInfo> {
        return listOf(
            HudInfo.default(HudType.PROTO_HUD_TYPE_CREW, 1),
            HudInfo.default(HudType.PROTO_HUD_TYPE_NINJA, -1),
            HudInfo.default(HudType.PROTO_HUD_TYPE_EQUIPMENT, 8),
            HudInfo.default(HudType.PROTO_HUD_TYPE_FRIENDS, 1),
            HudInfo.default(HudType.PROTO_HUD_TYPE_GUILD, 16),
            HudInfo.default(HudType.PROTO_HUD_TYPE_ELITE, 20),
            HudInfo.default(HudType.PROTO_HUD_TYPE_SHOP, 1),
            HudInfo.default(HudType.PROTO_HUD_TYPE_DUNGEON, 1),
            HudInfo.default(HudType.PROTO_HUD_TYPE_TALENT, 7),
            HudInfo.flash(HudType.PROTO_HUD_TYPE_EXAM, 14),
            HudInfo.default(HudType.PROTO_HUD_TYPE_BLACK_MARKET, 25),
            HudInfo.default(HudType.PROTO_HUD_TYPE_TEAM, 25),
            HudInfo.default(HudType.PROTO_HUD_TYPE_ARENA, 21),
            HudInfo.default(HudType.PROTO_HUD_TYPE_ROLE_PROMOTE, 24),
            HudInfo.default(HudType.PROTO_HUD_TYPE_HURT_LIFE, 65),
            HudInfo.default(HudType.PROTO_HUD_TYPE_TEAM_DUNGEON, 30),
            HudInfo.default(HudType.PROTO_HUD_TYPE_NINJA_PRACTICE, 22),
            HudInfo.default(HudType.PROTO_HUD_TYPE_FORGE_PROPERTY, 40),
            HudInfo.default(HudType.PROTO_HUD_TYPE_FORGE_QUALITY, 45),
            HudInfo.default(HudType.PROTO_HUD_TYPE_NINJA_PROPS, 30),
            HudInfo.flash(HudType.PROTO_HUD_TYPE_RANK_BATTLE, 26),
            HudInfo.default(HudType.PROTO_HUD_TYPE_DUNGEON_RAIDS, 20),
            HudInfo.default(HudType.PROTO_HUD_TYPE_WORLD_BOSS, 22),
            HudInfo.default(HudType.PROTO_HUD_TYPE_FAMILY, 18),
            HudInfo.default(HudType.PROTO_HUD_TYPE_OFFER_TASK, 17),
            HudInfo.flash(HudType.PROTO_HUD_TYPE_FOISON, 23),
            HudInfo.flash(HudType.PROTO_HUD_TYPE_EXPEDITION, 28),
            HudInfo.default(HudType.PROTO_HUD_TYPE_NINJA_AWAKE, 30),
            HudInfo.default(HudType.PROTO_HUD_TYPE_CARD_PACK, 11),
            HudInfo.flash(HudType.PROTO_HUD_TYPE_BRINGIN_MONEY, 13),
            HudInfo.flash(HudType.PROTO_HUD_TYPE_WELFARE_HALL, 5),
            HudInfo.default(HudType.PROTO_HUD_TYPE_BATTLE_ROYALE, 30),
            HudInfo.default(HudType.PROTO_HUD_TYPE_SUMMON_MONSTER, 50),
            HudInfo.default(HudType.PROTO_HUD_TYPE_RANK_BATTLE_DOWN, 45),
            HudInfo.default(HudType.PROTO_HUD_TYPE_RANK_BATTLE_UP, 55),
            HudInfo.default(HudType.PROTO_HUD_TYPE_CHIP_STORE, 30),
            HudInfo.default(HudType.PROTO_HUD_TYPE_TABARD, 43),
            HudInfo.default(HudType.PROTO_HUD_TYPE_ESCORT_TASK, 16),
            HudInfo.default(HudType.PROTO_HUD_TYPE_TACTIC, 60),
            HudInfo.default(HudType.PROTO_HUD_TYPE_BEFALL_DUNGEON, 39),
            HudInfo.default(HudType.PROTO_HUD_TYPE_WANTED_TASK, 55),
            HudInfo.flash(HudType.PROTO_HUD_TYPE_TREASURE_MAP, 55),
            HudInfo.default(HudType.PROTO_HUD_TYPE_WAR_WORSHIP, 40),
            HudInfo.default(HudType.PROTO_HUD_TYPE_NINJA_PROPS_RECAST, 80),
            HudInfo.default(HudType.PROTO_HUD_TYPE_KNOW_EDGE_TEST, 30),
            HudInfo.default(HudType.PROTO_HUD_TYPE_FASHION, 44),
            HudInfo.flash(HudType.PROTO_HUD_TYPE_STONE_ACTIVITY, 48),
            HudInfo.default(HudType.PROTO_HUD_TYPE_UNIVERSE_PRE, 70),
            HudInfo.default(HudType.PROTO_HUD_TYPE_BATH, 40),
            HudInfo.default(HudType.PROTO_HUD_TYPE_SAVE_FORMATION_1, -1),
            HudInfo.default(HudType.PROTO_HUD_TYPE_SAVE_FORMATION_2, 45),
            HudInfo.default(HudType.PROTO_HUD_TYPE_SAVE_FORMATION_3, 65),
            HudInfo.default(HudType.PROTO_HUD_TYPE_SECOND_AWAKEN, 60),
            HudInfo.default(HudType.PROTO_HUD_TYPE_CHALLENGE_TOWER, 65),
            HudInfo.default(HudType.PROTO_HUD_TYPE_SAVE_JINCHUURIKI, 30),
            HudInfo.default(HudType.PROTO_HUD_TYPE_EQUIP_FUZHOU, 65),
            HudInfo.default(HudType.PROTO_HUD_TYPE_FAMILY_NINJA, 0),
            HudInfo.default(HudType.PROTO_HUD_TYPE_WANTED_TASK, 58),
            HudInfo.default(HudType.PROTO_HUD_TYPE_MOOD_LIVE, 20),
            HudInfo.default(HudType.PROTO_HUD_TYPE_MONSTER_TRAIN, 53),
            HudInfo.default(HudType.PROTO_HUD_TYPE_NINJA_COLLECTION, 29),
            HudInfo.default(HudType.PROTO_HUD_TYPE_BAOJU, 68),
            HudInfo.default(HudType.PROTO_HUD_TYPE_MINECRAFT, 68),
            HudInfo.default(HudType.PROTO_HUD_TYPE_FREE_PK, 49),
            HudInfo.default(HudType.PROTO_HUD_TYPE_HONOR, 27),
            HudInfo.default(HudType.PROTO_HUD_TYPE_ACTIVITY_DASHBORD, 16),
            HudInfo.default(HudType.PROTO_HUD_TYPE_REBEL_NINJA, 49),
            HudInfo.default(HudType.PROTO_HUD_TYPE_AI, 52),
            HudInfo.default(HudType.PROTO_HUD_TYPE_FROG_PRACTICE, 64),
            HudInfo.default(HudType.PROTO_HUD_TYPE_VARIETY_SHOP, 11),
            HudInfo.default(HudType.PROTO_HUD_TYPE_ASSIST_CARD, 58),
            HudInfo.default(HudType.PROTO_HUD_TYPE_BATTLE_ROYAL2, 30),
            HudInfo.default(HudType.PROTO_HUD_TYPE_TOW, 40),
            HudInfo.default(HudType.PROTO_HUD_TYPE_WAR_WORSHIP2, 40),
            HudInfo.default(HudType.PROTO_HUD_TYPE_SEASON_TASK, 30),
            HudInfo.default(HudType.PROTO_HUD_TYPE_NINJA_MANUAL, 1),
            HudInfo.default(HudType.PROTO_HUD_TYPE_ARENA_THEME, 60),
            HudInfo.default(HudType.PROTO_HUD_TYPE_ELEM_ATTR, 54),
            HudInfo.default(HudType.PROTO_HUD_TYPE_NINJA_HIRE, 12),
            HudInfo.default(HudType.PROTO_HUD_TYPE_NEW_TREASURE, 30),
            HudInfo.default(HudType.PROTO_HUD_TYPE_NINJA_COHESION, 56),
            HudInfo.default(HudType.PROTO_HUD_TYPE_TALENT_MASK, 80),
            HudInfo.default(HudType.PROTO_HUD_TYPE_NINJA_REEL, 70),
            HudInfo.flash(HudType.PROTO_HUD_TYPE_INFINITE_IDOL, 52),
            HudInfo.flash(HudType.PROTO_HUD_TYPE_JDC, 60),
            HudInfo.flash(HudType.PROTO_HUD_TYPE_TEN_COMING, 20),
            HudInfo.default(HudType.PROTO_HUD_TYPE_NINJA_MOOD, 32),
            HudInfo.flash(HudType.PROTO_HUD_TYPE_GROWTH_SCROLL, 1),
        )
    }

    private fun unopenedList(): List<HudInfo> {
        return listOf(
            HudInfo(HudType.PROTO_HUD_TYPE_BASE, null, 999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_ACTIVITY_TASK, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_TREASURE, null, 100, null),
            HudInfo(HudType.PROTO_HUD_TYPE_UPGRADE_STAR, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_SIGN, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_SEVEN_DAYS, null, 6, null),
            HudInfo(HudType.PROTO_HUD_TYPE_DAILY_TASK, null, 150, null),
            HudInfo(HudType.PROTO_HUD_TYPE_FIRST_SAVE, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_OPEN_SERVICE, null, 1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_WEI_DUAN_BUTTON, null, 5, null),
            HudInfo(HudType.PROTO_HUD_TYPE_BLUE_DIAMOND, null, 999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_YELLOW_DIAMOND, null, 999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_NINJA_LIMIT, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_HOTTEST, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_TYPE_GUILD_STORE, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_TYPE_PRACTICE_TASK, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_QQ_VIP, null, 999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_3366, null, 999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_GUANJIA, null, 999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_TGP, null, 999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_XINYUE, null, 999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_TGP_BOX, null, 999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_QQGAME_ONLINE_AWARD, null, 999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_YE_JING_PIN, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_COME_BACK, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_YELLOW_DIAMOND_ZONE, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_BLUE_DIAMOND_ZONE, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_XINYUE_ZONE, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_ZHUANQU, null, 999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_MERGE_SERVER, null, 1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_YEYOUJIE, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_QQVIP_ZONE, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_QZONE_ONLINE_AWARD, null, 999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_QQBROWSER_LOGIN, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_QQGAME_LOGIN, null, 999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_DAKEHU, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_NEW_COME_BACK, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_NINJA_LEGEND, null, 999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_COME_BACK_V2, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_NEW_OPEN_SERVICE, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_INVESTMENT_PLAN, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_FIRST_GOLD_SAVE, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_VIP_MEDAL, null, 999999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_NARUTO_PAY_VIP, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_GUANJIA_HEZI, null, 999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_ACTIVITY_SUMMER, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_QQ_BROWSER, null, 999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_QQ_PET, null, 999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_HOLIDAY_ACT, null, 1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_SERVER_MERGE_NEW, null, 1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_SERVER_MERGE_BUCHANG, null, 1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_GET_INCOME, null, 1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_FARM_BACK, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_WELCOME, null, 999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_LUCKY_STAR, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_UNIVERSE_TRIAL, null, 70, null),
            HudInfo(HudType.PROTO_HUD_TYPE_SPRING_BEANS, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_PET_NEW_YEAR, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_FARM_NEW_YEAR, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_FIRE_FLOWERS, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_GONGCE_LOGIN, null, 1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_PRE_HYUGA, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_POST_HYUGA, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_NZSG_PET, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_NZSG_FARM, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_SPECIAL_NINJA, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_BETA_RECOME, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_PLAYER_INHERIT, null, 999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_FOUR_MERGE_ACTIVITY, null, 999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_TEN_ANNIVERSARY, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_COMMUNITY, null, 999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_WEIDUAN, null, 999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_OPEN_SERVICE_LUCKY_WHEEL, null, 999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_SUMMON_ACTIVITY, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_MOBILE_COLLECT, null, 999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_QUANFU_LUCKY_WHEEL, null, 999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_NOVICE_FINANCE, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_DISCOUNT_VIP, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_DAILY_GIFT, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_SUMMON_TEST, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_LUCKY_KRYPTON, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_FOLLOW_ATTACK_TRIAL, null, 999, null),
            HudInfo(HudType.PROTO_HUD_TYPE_OPEN_SERVICE_RECHARGE_RANK, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_YIYUAN_PURCHASE, null, -1, null),
            HudInfo(HudType.PROTO_HUD_TYPE_COME_BACK_V3, null, -1, null)
        )
    }
}
