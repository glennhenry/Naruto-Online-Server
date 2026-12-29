package game.ninjaExam

import kotlinx.serialization.Serializable

@Serializable
data class ExamStageItemInfo(
    val stage: UInt = 1u,
    val examItemInfo: List<ExamItemInfo> = emptyList()
) {
    companion object {
        fun dummy(): ExamStageItemInfo {
            return ExamStageItemInfo(
                1u, listOf(ExamItemInfo.dummy())
            )
        }
    }
}
