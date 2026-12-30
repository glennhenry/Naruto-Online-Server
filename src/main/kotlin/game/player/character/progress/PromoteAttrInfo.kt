package game.player.character.progress

import kotlinx.serialization.Serializable

@Serializable
data class PromoteAttrInfo(
    val oldRolePromoteLevel: Int = 0,
    val oldRoleHp: Int = 0,
    val oldRoleBodyAttack: Int = 0,
    val oldRoleBodyDefense: Int = 0,
    val oldRoleNinjaAttack: Int = 0,
    val oldRoleNinjaDefense: Int = 0,
    val oldRoleNinjaAllAttr: Int = 0,
    val newRolePromoteLevel: Int = 0,
    val newRoleHp: Int = 0,
    val newRoleBodyAttack: Int = 0,
    val newRoleBodyDefense: Int = 0,
    val newRoleNinjaAttack: Int = 0,
    val newRoleNinjaDefense: Int = 0,
    val newRoleNinjaAllAttr: Int = 0,
)
