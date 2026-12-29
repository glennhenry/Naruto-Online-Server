package game.ninjaExam

import kotlinx.serialization.Serializable

@Serializable
data class NinjaExamInfo(
    val maxStage: UInt = 1u,
    val currStage: UInt = 1u,
    val totalExp: UInt = 0u,
    val freeCount: UInt = 0u,
    val raidsTime: UInt = 0u,
    val myRank: UInt = 0u,
    val totalMoney: UInt = 0u
) {
    companion object {
        fun dummy(): NinjaExamInfo {
            return NinjaExamInfo(
                maxStage = 100u,
                currStage = 1u,
                totalExp = 0u,
                // sweep attempts
                freeCount = 1u,
                raidsTime = 1u,
                myRank = 1u,
                totalMoney = 100u
            )
        }
    }
}
