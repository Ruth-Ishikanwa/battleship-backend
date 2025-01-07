package be.kdg.battleship.core;

import be.kdg.battleship.domain.PlayerAchievement;
import be.kdg.battleship.ports.out.PlayerAchievementAssessor;

import java.util.Optional;
import java.util.UUID;

public class PlayerAchievementAssessorStub implements PlayerAchievementAssessor {
    @Override
    public Optional<PlayerAchievement> playerAchievement(UUID matchId, UUID playerId) {
        return Optional.empty();
    }
}
