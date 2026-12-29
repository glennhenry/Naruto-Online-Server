package game.activities.signIn

import game.activities.AwardPackageBox
import kotlinx.serialization.Serializable

@Serializable
data class SignInData(
    val totalMonthSignCount: UInt = 0u,

    // multiplied by 1000 in client, server send milliseconds as seconds
    val curTime: UInt = 0u,

    // this mustn't be empty and must be filled for each day of the calendar
    // use number 3 if signed in
    // for example, in december, must sent a list with 31 elements
    val monthSignStatus: List<UInt>,
    val packageBoxes: List<AwardPackageBox> = emptyList()
)
