package game.player.ninja

import kotlinx.serialization.Serializable

@Serializable
data class NinjaPropertyStrengthenInfoList(
    val hp: NinjaPropertyStrengthenInfo = NinjaPropertyStrengthenInfo(),
    val attack: NinjaPropertyStrengthenInfo = NinjaPropertyStrengthenInfo(),
    val defense: NinjaPropertyStrengthenInfo = NinjaPropertyStrengthenInfo(),
    val ninjaAttack: NinjaPropertyStrengthenInfo = NinjaPropertyStrengthenInfo(),
    val ninjaDefense: NinjaPropertyStrengthenInfo = NinjaPropertyStrengthenInfo()
)
