package be.kdg.battleship.ports.out;

import be.kdg.battleship.domain.PlayerAchievement;

import java.util.Optional;
import java.util.UUID;

public interface PlayerAchievementAssessor {
    Optional<PlayerAchievement> playerAchievement(UUID matchId, UUID playerId);
}
