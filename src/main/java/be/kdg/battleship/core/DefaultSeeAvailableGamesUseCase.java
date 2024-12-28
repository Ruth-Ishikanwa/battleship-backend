package be.kdg.battleship.core;

import be.kdg.battleship.adapters.in.web.GameController;
import be.kdg.battleship.domain.Game;
import be.kdg.battleship.ports.in.SeeAvailableGamesCommand;
import be.kdg.battleship.ports.in.SeeAvailableGamesUseCase;
import be.kdg.battleship.ports.out.GameLoadPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class DefaultSeeAvailableGamesUseCase implements SeeAvailableGamesUseCase {
    private static final Logger LOGGER = LoggerFactory.getLogger(DefaultSeeAvailableGamesUseCase.class);

    private final GameLoadPort gameLoadPort;

    public DefaultSeeAvailableGamesUseCase(GameLoadPort gameLoadPort) {
        this.gameLoadPort = gameLoadPort;
    }

    @Override
    public List<Game> getAvailableGames(SeeAvailableGamesCommand command) {
        LOGGER.info("DefaultSeeAvailableGamesUseCase is running getAvailableGames");
        return gameLoadPort.loadAvailableGames(command.userId());
    }
}
