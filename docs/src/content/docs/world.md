---
title: World
slug: world
description: World docs
---

This document explain the Naruto Online world.

### Scene

Scene is a particular area in the game. Scene has ID (e.g., 2015003 for South Konoha). Each scene has NPCs, this is configured from `npccfg_scene<scene_id>.xml`. This scene configuration is read by client to spawn NPCs.

#### NPCs

NPCs includes static character player can interact with and portals to move between scene or area.

Although portals exist on each scene configuration, the client do not read these and expect the server to send every portals in the `GetNpcLocation` request. This is because particular portal has level requirement and dynamic availability.

Along with portals, it is expected for server to send any necessary NPCs in the response such as quest NPCs (e.g., Third Hokage in rooftoop for new player).

### Teleporation

Opening the world map, player can select a location to teleport to. When teleporting, the player send request `UseSceneTeleport`, and the server is expected to respond with destination scene ID as well as the exact position of the player spawn.

In the real game, teleporting to any particular scene always result in the same position. The position is similar to when you enter the scene manually by walking through a portal.

For teleporation, the server needs to consult `PortalConfig.xml` that contains every portals in the game including their destination scene and position. Expectedly, one position should be chosen for each scene. Which position to use is up to the server, but it should likely mirror the real game.

:::note
As of now, our server reads `PortalConfig.xml` from top to bottom and simply pick the last location that come. This is still inaccurate, for example, teleporting to Final Valley should spawn you from the south portal.
:::

### Coordinate

Naruto Online set a coordinate in the world. This can be seen in top right next to the map name.

The coordinate system that is shown is divided by 10. In other word, if your position is showing {83,81}, it actually means {830,810}, where the last added decimal place typically does not differ visually (only inside the client engine).

### Movement

When player click a point in the world, unless that point is the current position, the command `SelfMoveToPixcelCommand` will be fired.

The handler will be `PlayerMoveExecuter`. Under the hood, it also check things like:

- Player ability to move; if player is under a team and is not leader, they can't move.
- Pathfinding.

Afterward, it fires the command `RequestSelfMoveToCommand`, which is executed by `PlayerProtoExecuter`. It then makes a `REQ_MOVE_TO` request to the server. The server receives the payload `ProtoPlayerMoveRequest` that contains a list that has the point of movement source and destination.

It isn't necessary for the server to return back any response.

In multiplayer condition, the server should share the movement to all players in the scene.

#### World Map Movement

If the player select a particular area in the world map, it will instruct the player to move to that area automatically.

This will also generate `REQ_MOVE_TO` command, but there will be some differences:

- The first `REQ_MOVE_TO` request send the payload of the player initial position and the portal destination to exit from that area. (2 length points array)
- When a new area is entered, it then send another `REQ_MOVE_TO` request from the portal source of the previous area, with a potentially array of points larger than 2. The array of points here refer to the pathfinding step — probably used to make player's movement smooth to other player.

For example, from South Konoha to Island Turtle:

1. `REQ_MOVE_TO` points [initialPosition, exitPortalPosition(south east portal)]
2. Entered Konoha Forest `REQ_MOVE_TO` points [portalSourcePosition, somePointInKonohaForest1, somePointInKonohaForest2, somePointInKonohaForest3, somePointInKonohaForest4, exitPortalPosition (south east portal)]
3. Entered Grassy Coast `REQ_MOVE_TO` points [portalSourcePosition(north west portal), somePointInGrassyCoast1, somePointInGrassyCoast2, somePointInGrassyCoast3, exitPortalPosition(north east portal)]

and so on... until it reaches Island Turtle
