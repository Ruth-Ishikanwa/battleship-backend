package be.kdg.battleship.core;

import be.kdg.battleship.domain.Match;
import be.kdg.battleship.domain.PlayerAchievement;
import be.kdg.battleship.domain.Ship;
import be.kdg.battleship.domain.Turn;

import be.kdg.battleship.exceptions.MatchNotFoundException;
import be.kdg.battleship.exceptions.TurnForbiddenException;
import be.kdg.battleship.ports.in.TakeTurnCommand;
import be.kdg.battleship.ports.in.TakeTurnUseCase;
import be.kdg.battleship.ports.out.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class DefaultTakeTurnUseCase implements TakeTurnUseCase {
    private static final Logger LOGGER = LoggerFactory.getLogger(DefaultTakeTurnUseCase.class);
    private final MatchLoadPort matchLoadPort;
    private final ShipUpdatePort shipUpdatePort;
    private final ShipLoadPort shipLoadPort;
    private final MatchUpdatePort matchUpdatePort;
    private final List<TurnTakenPort> turnTakenPorts;
    private final MatchEndedPort matchEndedPort;
    private final PlayerAchievementAssessor playerAchievementAssessor;
    private final PlayerAchievementCreatedPort playerAchievementCreatedPort;

    public DefaultTakeTurnUseCase(MatchLoadPort matchLoadPort, ShipUpdatePort shipUpdatePort, ShipLoadPort shipLoadPort, MatchUpdatePort matchUpdatePort, List<TurnTakenPort> turnTakenPorts, MatchEndedPort matchEndedPort, PlayerAchievementAssessor playerAchievementAssessor, PlayerAchievementCreatedPort playerAchievementCreatedPort) {
        this.matchLoadPort = matchLoadPort;
        this.shipUpdatePort = shipUpdatePort;
        this.shipLoadPort = shipLoadPort;
        this.matchUpdatePort = matchUpdatePort;
        this.turnTakenPorts = turnTakenPorts;
        this.matchEndedPort = matchEndedPort;
        this.playerAchievementAssessor = playerAchievementAssessor;
        this.playerAchievementCreatedPort = playerAchievementCreatedPort;
    }

    @Override
    public Match takeTurn(TakeTurnCommand command) {
        LOGGER.info("DefaultTakeTurnUseCase is running takeTurn with command {}", command);
        Optional<Match> matchOptional = matchLoadPort.loadGame(command.gameId());
        if (matchOptional.isEmpty()){
            throw new MatchNotFoundException(String.format("Match with ID %s does not exist", command.gameId()));
        }
        Match match = matchOptional.get();
        if (!match.hasPlayer(command.playerId()) || !match.playerCanTakeTurn(command.playerId()) || match.isOver()){
            throw new TurnForbiddenException(String.format("Player with ID %s cannot take a turn in match with ID %s",command.playerId(), command.gameId()));
        }
        Turn turn = match.takeTurn( command.attackX(), command.attackY());
        UUID shipId = turn.getAttackedShipId();

        if (shipId != null){
            turn.incrementPointsEarned();
            Optional<Ship> shipOptional = shipLoadPort.loadShipById(shipId);
            if (shipOptional.isPresent()){
                Ship ship = shipOptional.get();
                ship.hit();
                shipUpdatePort.updateShip(ship);
            }
        }
        match = matchUpdatePort.matchUpdated(match);
        turnTakenPorts.forEach(turnPort -> turnPort.turnTaken(turn));
        playerAchievementAssessor.playerAchievement(match.getId(), turn.getPlayerId())
                .ifPresent(playerAchievementCreatedPort::playerAchievementCreated);
        if (match.isOver()){
            LOGGER.info("Match ID {} has ended", match.getId());
            matchEndedPort.matchEnded(match);
        }
        return match;
    }
}
