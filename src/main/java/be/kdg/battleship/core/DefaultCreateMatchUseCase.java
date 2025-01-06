package be.kdg.battleship.core;

import be.kdg.battleship.domain.Match;
import be.kdg.battleship.ports.in.StartGameCommand;
import be.kdg.battleship.ports.in.CreateMatchUseCase;
import be.kdg.battleship.ports.out.MatchCreatedPort;
import be.kdg.battleship.ports.out.MatchLoadPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DefaultCreateMatchUseCase implements CreateMatchUseCase {
    private static final Logger LOGGER = LoggerFactory.getLogger(DefaultCreateMatchUseCase.class);
    private final List<MatchCreatedPort> matchCreatedPortList;
    private final MatchLoadPort matchLoadPort;

    public DefaultCreateMatchUseCase(List<MatchCreatedPort> matchCreatedPortList, MatchLoadPort matchLoadPort) {
        this.matchCreatedPortList = matchCreatedPortList;
        this.matchLoadPort = matchLoadPort;
    }

    @Override
    public Match createGame(StartGameCommand command) {
        LOGGER.info("DefaultCreateMatchUseCase is running createGame with command {}", command);
        Optional<Match> gameOptional = matchLoadPort.loadGame(command.matchId());

        if (gameOptional.isEmpty()) {
            LOGGER.info("DefaultCreateMatchUseCase could not retrieve match with id {}, creating", command.matchId());
            Match match = new Match(command.matchId(), command.player1Id(), command.player2Id());
            matchCreatedPortList.forEach(matchCreatedPort -> matchCreatedPort.matchCreated(match));
            return match;
        }
        LOGGER.info("DefaultCreateMatchUseCase retrieved game with id {}", command.matchId());
        return gameOptional.get();
    }
}
