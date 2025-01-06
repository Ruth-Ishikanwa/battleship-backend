package be.kdg.battleship.core;

import be.kdg.battleship.domain.Match;
import be.kdg.battleship.ports.in.SeeAvailableGamesCommand;
import be.kdg.battleship.ports.in.SeeAvailableGamesUseCase;
import be.kdg.battleship.ports.out.MatchLoadPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DefaultSeeAvailableGamesUseCase implements SeeAvailableGamesUseCase {
    private static final Logger LOGGER = LoggerFactory.getLogger(DefaultSeeAvailableGamesUseCase.class);

    private final MatchLoadPort matchLoadPort;

    public DefaultSeeAvailableGamesUseCase(MatchLoadPort matchLoadPort) {
        this.matchLoadPort = matchLoadPort;
    }

    @Override
    public List<Match> getAvailableGames(SeeAvailableGamesCommand command) {
        LOGGER.info("DefaultSeeAvailableGamesUseCase is running getAvailableGames");
        List<Match> matches = matchLoadPort.loadAvailableGames(command.userId());
        LOGGER.info("getAvailableGames is returning {}", matches);
        return matches;
    }
}
