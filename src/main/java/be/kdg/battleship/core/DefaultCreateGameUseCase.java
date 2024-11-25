package be.kdg.battleship.core;

import be.kdg.battleship.adapters.in.amqp.CreateNewGameListener;
import be.kdg.battleship.domain.Game;
import be.kdg.battleship.ports.in.StartGameCommand;
import be.kdg.battleship.ports.in.CreateGameUseCase;
import be.kdg.battleship.ports.out.GameCreatedPort;
import be.kdg.battleship.ports.out.GameLoadPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class DefaultCreateGameUseCase implements CreateGameUseCase {
    private static final Logger LOGGER = LoggerFactory.getLogger(DefaultCreateGameUseCase.class);
    private final List<GameCreatedPort> gameCreatedPortList;
    private final GameLoadPort gameLoadPort;

    public DefaultCreateGameUseCase(List<GameCreatedPort> gameCreatedPortList, GameLoadPort gameLoadPort) {
        this.gameCreatedPortList = gameCreatedPortList;
        this.gameLoadPort = gameLoadPort;
    }

    @Override
    public Game createGame(StartGameCommand command) {
        LOGGER.info("DefaultCreateGameUseCase is running createGame with command {}", command);
        Optional<Game> gameOptional = gameLoadPort.loadGame(command.matchId());

        if (gameOptional.isEmpty()) {
            LOGGER.info("DefaultCreateGameUseCase could not retrieve game with id {}, creating", command.matchId());
            Game game = new Game(command.matchId(), command.player1Id(), command.player2Id());
            gameCreatedPortList.forEach(gameCreatedPort -> gameCreatedPort.gameCreated(game));
            return game;
        }
        LOGGER.info("DefaultCreateGameUseCase retrieved game with id {}", command.matchId());
        return gameOptional.get();
    }
}
