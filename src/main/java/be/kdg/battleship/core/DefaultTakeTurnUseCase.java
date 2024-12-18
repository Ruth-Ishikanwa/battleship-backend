package be.kdg.battleship.core;

import be.kdg.battleship.domain.Game;
import be.kdg.battleship.domain.Ship;
import be.kdg.battleship.domain.Turn;
import be.kdg.battleship.exceptions.GameNotFoundException;
import be.kdg.battleship.exceptions.TurnForbiddenException;
import be.kdg.battleship.ports.in.TakeTurnCommand;
import be.kdg.battleship.ports.in.TakeTurnUseCase;
import be.kdg.battleship.ports.out.GameLoadPort;
import be.kdg.battleship.ports.out.GameUpdatePort;
import be.kdg.battleship.ports.out.ShipLoadPort;
import be.kdg.battleship.ports.out.ShipUpdatePort;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class DefaultTakeTurnUseCase implements TakeTurnUseCase {
    private static final Logger LOGGER = LoggerFactory.getLogger(DefaultTakeTurnUseCase.class);
    private final GameLoadPort gameLoadPort;
    private final ShipUpdatePort shipUpdatePort;
    private final ShipLoadPort shipLoadPort;

    private final List<GameUpdatePort> gameUpdatePorts;

    public DefaultTakeTurnUseCase(GameLoadPort gameLoadPort, ShipUpdatePort shipUpdatePort, ShipLoadPort shipLoadPort, List<GameUpdatePort> gameUpdatePorts) {
        this.gameLoadPort = gameLoadPort;
        this.shipUpdatePort = shipUpdatePort;
        this.shipLoadPort = shipLoadPort;
        this.gameUpdatePorts = gameUpdatePorts;
    }

    @Override
    public Game takeTurn(TakeTurnCommand command) {
        LOGGER.info("DefaultTakeTurnUseCase is running takeTurn with command {}", command);
        Optional<Game> gameOptional = gameLoadPort.loadGame(command.gameId());
        if (gameOptional.isEmpty()){
            throw new GameNotFoundException(String.format("Game with ID %s does not exist", command.gameId()));
        }
        Game game = gameOptional.get();
        if (!game.hasPlayer(command.playerId()) || !game.playerCanTakeTurn(command.playerId()) || game.isOver()){
            throw new TurnForbiddenException(String.format("Player with ID %s cannot take a turn in game with ID %s",command.playerId(), command.gameId()));
        }
        Turn turn = game.takeTurn( command.attackX(), command.attackY());
        UUID shipId = turn.getAttackedShipId();
        if (shipId != null){
            Optional<Ship> shipOptional = shipLoadPort.loadShipById(shipId);
            if (shipOptional.isPresent()){
                Ship ship = shipOptional.get();
                ship.hit();
                shipUpdatePort.updateShip(ship);
            }
        }
        gameUpdatePorts.forEach(port -> port.updateGame(game));
        return game;
    }
}
