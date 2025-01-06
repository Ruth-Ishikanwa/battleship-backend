package be.kdg.battleship.core;

import be.kdg.battleship.domain.Match;
import be.kdg.battleship.exceptions.MatchNotFoundException;
import be.kdg.battleship.ports.in.SeeMatchStatusCommand;
import be.kdg.battleship.ports.in.SeeMatchStatusUseCase;
import be.kdg.battleship.ports.out.MatchLoadPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DefaultSeeMatchStatusUseCase implements SeeMatchStatusUseCase {
    private static final Logger LOGGER = LoggerFactory.getLogger(DefaultSeeMatchStatusUseCase.class);
    private final MatchLoadPort matchLoadPort;

    public DefaultSeeMatchStatusUseCase(MatchLoadPort matchLoadPort) {
        this.matchLoadPort = matchLoadPort;
    }

    @Override
    public Match seeMatchStatus(SeeMatchStatusCommand command) {
        LOGGER.info("DefaultSeeMatchStatusUseCase is running seeGameStatus with command {}", command);
        Optional<Match> gameOptional = matchLoadPort.loadGame(command.gameId());
        if (gameOptional.isEmpty()){
            throw new MatchNotFoundException(String.format("Could not find game with id %s", command.gameId()));
        }
        return gameOptional.get();
    }
}
