package game.player.formation

import encore.annotation.Encode
import encore.annotation.IntType
import encore.annotation.Type
import game.player.ninja.SecondAwakeInfoList
import kotlinx.serialization.EncodeDefault.Mode
import kotlinx.serialization.Serializable

@Serializable
data class NinjaArrange(
    val ninjaSeq: UInt = 0u,
    @IntType(Type.SIGNED) val location: Int = 0,
    @IntType(Type.SIGNED) val ninjaId: Int = 0,
    @IntType(Type.SIGNED) val hp: Int = 0,
    @IntType(Type.SIGNED) val ulimitHp: Int = 0,
    @IntType(Type.SIGNED) val posQueue: Int = 0,
    @IntType(Type.SIGNED) val starLevel: Int = 0,
    @IntType(Type.SIGNED) val ninjaLevel: Int = 0,
    @IntType(Type.SIGNED) val awakenLevel: Int = 0,
    val secondAwakenLevel: UInt = 0u,
    @Encode(Mode.NEVER) val secondAwakenInfoList: SecondAwakeInfoList? = null,
    val fashionId: Int = 0,
)
