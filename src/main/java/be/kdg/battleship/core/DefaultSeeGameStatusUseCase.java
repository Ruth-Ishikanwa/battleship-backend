package be.kdg.battleship.core;

import be.kdg.battleship.domain.Game;
import be.kdg.battleship.exceptions.GameNotFoundException;
import be.kdg.battleship.ports.in.SeeGameStatusCommand;
import be.kdg.battleship.ports.in.SeeGameStatusUseCase;
import be.kdg.battleship.ports.out.GameLoadPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DefaultSeeGameStatusUseCase implements SeeGameStatusUseCase {
    private static final Logger LOGGER = LoggerFactory.getLogger(DefaultSeeGameStatusUseCase.class);
    private final GameLoadPort gameLoadPort;

    public DefaultSeeGameStatusUseCase(GameLoadPort gameLoadPort) {
        this.gameLoadPort = gameLoadPort;
    }

    @Override
    public Game seeGameStatus(SeeGameStatusCommand command) {
        LOGGER.info("DefaultSeeGameStatusUseCase is running seeGameStatus with command {}", command);
        Optional<Game> gameOptional = gameLoadPort.loadGame(command.gameId());
        if (gameOptional.isEmpty()){
            throw new GameNotFoundException(String.format("Could not find game with id %s", command.gameId()));
        }
        return gameOptional.get();
    }
}
