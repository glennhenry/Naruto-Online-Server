package game.player.vip

import game.items.ItemInfo
import game.player.character.PlayerVipLevel
import game.player.common.NaurtoAllPropertyInfo
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.ProtoNumber

@ExperimentalSerializationApi
@Serializable
data class VIPPrivilegeInfo(
    @ProtoNumber(1) val vipLevel: PlayerVipLevel,
    @ProtoNumber(2) val price: Int,
    @ProtoNumber(3) val discountPrice: Int,
    @ProtoNumber(4) val lastDay: Int,
    @ProtoNumber(5) val autoOfferTask: Boolean,
    @ProtoNumber(6) val autoHuntLife: Boolean,
    @ProtoNumber(7) val autoSignIn: Boolean,
    @ProtoNumber(8) val strength: Int,
    @ProtoNumber(9) val strengthBuyNum: Int,
    @ProtoNumber(10) val dungeonExpPrecent: Int,
    @ProtoNumber(11) val eliteDungeonNum: Int,
    @ProtoNumber(12) val bringinMoney: Int,
    @ProtoNumber(13) val expeditionMoneyPrecent: Int,
    @ProtoNumber(14) val rankBattleNum: Int,
    @ProtoNumber(15) val patchSignIn: Int,
    @ProtoNumber(16) val dailyMoneyCoupon: Int,
    @ProtoNumber(17) val firstReward: List<ItemInfo>,
    @ProtoNumber(18) val weekendReward: Boolean,
    @ProtoNumber(19) val property: NaurtoAllPropertyInfo,
    @ProtoNumber(20) val canGetFirstReward: Boolean,
    @ProtoNumber(21) val sceneTeleportTimes: Int,
    @ProtoNumber(30) val discountPrice2: Int,
) {
    companion object {
        fun dummy(vipLevel: PlayerVipLevel): VIPPrivilegeInfo {
            return VIPPrivilegeInfo(
                vipLevel = vipLevel,
                price = 101,
                discountPrice = 100,
                lastDay = 0,
                autoOfferTask = true,
                autoHuntLife = true,
                autoSignIn = true,
                strength = 1,
                strengthBuyNum = 1,
                dungeonExpPrecent = 15,
                eliteDungeonNum = 5,
                bringinMoney = 2,
                expeditionMoneyPrecent = 4,
                rankBattleNum = 10,
                patchSignIn = 1,
                dailyMoneyCoupon = 200,
                firstReward = listOf(ItemInfo.dummy()),
                weekendReward = true,
                property = NaurtoAllPropertyInfo.dummy(),
                canGetFirstReward = true,
                sceneTeleportTimes = 20,
                discountPrice2 = 100
            )
        }
    }
}
