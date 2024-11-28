package be.kdg.battleship.core;

import be.kdg.battleship.domain.Game;
import be.kdg.battleship.exceptions.GameNotFoundException;
import be.kdg.battleship.exceptions.TurnForbiddenException;
import be.kdg.battleship.ports.in.TakeTurnCommand;
import be.kdg.battleship.ports.in.TakeTurnUseCase;
import be.kdg.battleship.ports.out.GameLoadPort;
import be.kdg.battleship.ports.out.GameUpdatePort;
import jakarta.persistence.Entity;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DefaultTakeTurnUseCase implements TakeTurnUseCase {
    private final GameLoadPort gameLoadPort;

    private final List<GameUpdatePort> gameUpdatePorts;

    public DefaultTakeTurnUseCase(GameLoadPort gameLoadPort, List<GameUpdatePort> gameUpdatePorts) {
        this.gameLoadPort = gameLoadPort;
        this.gameUpdatePorts = gameUpdatePorts;
    }

    @Override
    public Game takeTurn(TakeTurnCommand command) {
        Optional<Game> gameOptional = gameLoadPort.loadGame(command.gameId());
        if (gameOptional.isEmpty()){
            throw new GameNotFoundException(String.format("Game with ID %s does not exist", command.gameId()));
        }
        Game game = gameOptional.get();
        if (!game.hasPlayer(command.playerId()) || !game.playerCanTakeTurn(command.playerId()) || game.isOver()){
            throw new TurnForbiddenException(String.format("Player with ID %s cannot take a turn in game with ID %s",command.playerId(), command.gameId()));
        }
        game.takeTurn( command.attackX(), command.attackY());
        gameUpdatePorts.forEach(port -> port.updateGame(game));
        return game;
    }
}
