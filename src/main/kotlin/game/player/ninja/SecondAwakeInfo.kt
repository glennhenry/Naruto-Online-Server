package game.player.ninja

import encore.annotation.Encode
import kotlinx.serialization.EncodeDefault.Mode
import kotlinx.serialization.Serializable

@Serializable
data class SecondAwakeInfo(
    val needItemId: List<UInt> = emptyList(),
    val needItemNum: List<UInt> = emptyList(),
    val haveItemNum: List<UInt> = emptyList(),
    val curSkillId: UInt = 0u,
    val secondAwakenSkillGrade: UInt = 0u,
    val allSkillId: List<UInt> = emptyList(),
    @Encode(Mode.NEVER) val metamorphicInfo: MetamorphicInfo? = null,
)
