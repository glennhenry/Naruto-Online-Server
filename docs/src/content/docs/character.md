---
title: Character
slug: character
description: Character docs
---

### HUD

HUD refers to in-game interface/feature/system. For example:

- Character
- Ninja
- Shop
- Daily Activity
- Recruit
- Konoha Great Tree

They aren't arbitrary interface in the game, but rather system that is only unlocked at certain level.

:::tip
In real example: after creating a character, player don't unlock Character, Ninja, or Talent interface directly, but after completing quest and leveled up.
:::

:::note
Hot Topics and Monthly Event are example of always-unlocked HUD.
:::

HUD aren't initialized by the client directly. This means a player won't have the Ninja interface even if their level is above the unlock requirement.

The server must send "notification" that tells the client which HUD are unlocked and not.

This notification is sent from `HudNotify`. It contains notify type:

- `PROTO_HUD_MESSAGE_TYPE_INCREASE` denotes a HUD being unlocked
- `PROTO_HUD_MESSAGE_TYPE_STATUS` that denotes a HUD updates its status
- `PROTO_HUD_MESSAGE_TYPE_ALL` if a single notification contains both

Other than that, there are:

- `hudList` list of `HudInfo`
- `unopenedList` list of `HudInfo`

A `HudInfo` represent the info of one HUD element:

- a `HudType`, there are hundred to choose from.
- `HudStatusType` (`DEFAULT`, `FLASH`, `DISAPPEAR`, `NEED_GUIDE`)
- `openLevel` tells the client to open the HUD if the player reached the level
- and `refreshTime` not sure

:::note
Interestingly, the HUD includes everything that exists in the game of English (CN system exists, though not sure if all).

For example, the old Chase Trial, old Daily Practice, Facebook Community Events, QQ VIP system, Reinforcing the Hyuga, Trials of Space Time, Grounds to Invest and many more.
:::

:::tip
The nice thing is: as long as the plugin SWF exists for the said system, our server should be able to implement it. This means we can play a system that does not exist or is already removed in the real game.

And apparently, for any system whose HUD shows a text (not `none`), such as system like Chase Trial, Support Mission, the plugin exists.
:::
