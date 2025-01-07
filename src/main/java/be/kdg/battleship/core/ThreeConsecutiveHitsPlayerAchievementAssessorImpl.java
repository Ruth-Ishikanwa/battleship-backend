package be.kdg.battleship.core;

import be.kdg.battleship.domain.PlayerAchievement;
import be.kdg.battleship.domain.Turn;
import be.kdg.battleship.ports.out.PlayerAchievementAssessor;
import be.kdg.battleship.ports.out.TurnLoadPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ThreeConsecutiveHitsPlayerAchievementAssessorImpl implements PlayerAchievementAssessor {
    private static final Logger LOGGER = LoggerFactory.getLogger(DefaultTakeTurnUseCase.class);
    private final TurnLoadPort turnLoadPort;

    public ThreeConsecutiveHitsPlayerAchievementAssessorImpl(TurnLoadPort turnLoadPort) {
        this.turnLoadPort = turnLoadPort;
    }

    @Override
    public Optional<PlayerAchievement> playerAchievement(UUID matchId, UUID playerId) {
        LOGGER.info("ThreeConsecutiveHitsPlayerAchievementAssessorImpl is running playerAchievement with match id {} and player id {}", matchId, playerId);
        List<Turn> turns = turnLoadPort.loadTurnsByMatchIdAndPlayerId(matchId, playerId);
        LOGGER.info("ThreeConsecutiveHitsPlayerAchievementAssessorImpl found turns of player {}", turns);
        List<Turn> mutableTurns = new ArrayList<>(turns);

        // Sort turns by dateTime in descending order
        mutableTurns.sort((t1, t2) -> t2.getDateTime().compareTo(t1.getDateTime()));

        if (mutableTurns.size() >= 3 &&
                mutableTurns.get(0).getPointsEarned() > 0 &&
                mutableTurns.get(1).getPointsEarned() > 0 &&
                mutableTurns.get(2).getPointsEarned() > 0) {
            PlayerAchievement playerAchievement = new PlayerAchievement(playerId, "Expert marksman", "Three successful strikes on the opponent's ship(s) in a row");
            LOGGER.info("ThreeConsecutiveHitsPlayerAchievementAssessorImpl is returning achievement {}", playerAchievement);
            return Optional.of(playerAchievement);
        }
        return Optional.empty();
    }
}
