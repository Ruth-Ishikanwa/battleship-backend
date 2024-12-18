package be.kdg.battleship.core;

import be.kdg.battleship.domain.Game;
import be.kdg.battleship.ports.in.SeeAvailableGamesCommand;
import be.kdg.battleship.ports.in.SeeAvailableGamesUseCase;
import be.kdg.battleship.ports.out.GameLoadPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class DefaultSeeAvailableGamesUseCase implements SeeAvailableGamesUseCase {

    private final GameLoadPort gameLoadPort;

    public DefaultSeeAvailableGamesUseCase(GameLoadPort gameLoadPort) {
        this.gameLoadPort = gameLoadPort;
    }

    @Override
    public List<Game> getAvailableGames(SeeAvailableGamesCommand command) {
        return gameLoadPort.loadAvailableGames(command.userId());
    }
}
