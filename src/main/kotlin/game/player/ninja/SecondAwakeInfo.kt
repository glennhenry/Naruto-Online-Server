package game.player.ninja

import kotlinx.serialization.Serializable

@Serializable
data class SecondAwakeInfo(
    val needItemId: List<UInt> = emptyList(),
    val needItemNum: List<UInt> = emptyList(),
    val haveItemNum: List<UInt> = emptyList(),
    val curSkillId: UInt = 0u,
    val secondAwakenSkillGrade: UInt = 0u,
    val allSkillId: List<UInt> = emptyList(),
    val metamorphicInfo: MetamorphicInfo? = null,
)
