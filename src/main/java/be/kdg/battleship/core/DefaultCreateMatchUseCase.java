package be.kdg.battleship.core;

import be.kdg.battleship.domain.Game;
import be.kdg.battleship.ports.in.StartGameCommand;
import be.kdg.battleship.ports.in.CreateMatchUseCase;
import be.kdg.battleship.ports.out.GameCreatedPort;
import be.kdg.battleship.ports.out.GameLoadPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DefaultCreateMatchUseCase implements CreateMatchUseCase {
    private static final Logger LOGGER = LoggerFactory.getLogger(DefaultCreateMatchUseCase.class);
    private final List<GameCreatedPort> gameCreatedPortList;
    private final GameLoadPort gameLoadPort;

    public DefaultCreateMatchUseCase(List<GameCreatedPort> gameCreatedPortList, GameLoadPort gameLoadPort) {
        this.gameCreatedPortList = gameCreatedPortList;
        this.gameLoadPort = gameLoadPort;
    }

    @Override
    public Game createGame(StartGameCommand command) {
        LOGGER.info("DefaultCreateMatchUseCase is running createGame with command {}", command);
        Optional<Game> gameOptional = gameLoadPort.loadGame(command.matchId());

        if (gameOptional.isEmpty()) {
            LOGGER.info("DefaultCreateMatchUseCase could not retrieve game with id {}, creating", command.matchId());
            Game game = new Game(command.matchId(), command.player1Id(), command.player2Id());
            gameCreatedPortList.forEach(gameCreatedPort -> gameCreatedPort.gameCreated(game));
            return game;
        }
        LOGGER.info("DefaultCreateMatchUseCase retrieved game with id {}", command.matchId());
        return gameOptional.get();
    }
}
