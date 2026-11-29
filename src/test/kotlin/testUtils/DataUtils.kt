package testUtils

import encore.account.model.Profile
import encore.time.TimeCenter
import encore.utils.hash
import game.core.mongo.collection.PlayerAccount
import game.core.mongo.collection.PlayerId

fun createAccount(playerId: PlayerId, username: String, password: String): PlayerAccount {
    return PlayerAccount(
        playerId = playerId,
        username = username,
        email = "$username@email.com",
        hashedPassword = hash(password),
        profile = createProfile(playerId)
    )
}

fun createProfile(playerId: PlayerId): Profile {
    val now = TimeCenter.now()
    return Profile(
        playerId = playerId,
        createdAt = now,
        lastActiveAt = now
    )
}
