package be.kdg.battleship.core;

import be.kdg.battleship.domain.Game;
import be.kdg.battleship.ports.in.TakeTurnCommand;
import be.kdg.battleship.ports.in.TakeTurnUseCase;
import be.kdg.battleship.ports.out.GameLoadPort;
import be.kdg.battleship.ports.out.GameUpdatePort;
import jakarta.persistence.Entity;

import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DefaultTakeTurnUseCase implements TakeTurnUseCase {
    private final GameLoadPort gameLoadPort;

    private final GameUpdatePort gameUpdatePort;

    public DefaultTakeTurnUseCase(GameLoadPort gameLoadPort, GameUpdatePort gameUpdatePort) {
        this.gameLoadPort = gameLoadPort;
        this.gameUpdatePort = gameUpdatePort;
    }

    @Override
    public void takeTurn(TakeTurnCommand command) {
        Optional<Game> gameOptional = gameLoadPort.loadGame(command.gameId());
        if (gameOptional.isEmpty()){
            return;
        }
        Game game = gameOptional.get();
        if (!game.hasPlayer(command.playerId())){
            return;
        }
        if (!game.playerCanTakeTurn(command.playerId())){
            return;
        }
        if (game.isOver()){
            return;
        }
        game.takeTurn( command.attackX(), command.attackY());
    }
}
