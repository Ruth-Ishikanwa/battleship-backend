package be.kdg.battleship.core;

import be.kdg.battleship.domain.Match;
import be.kdg.battleship.ports.out.MatchLoadPort;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class MatchLoadPortStub implements MatchLoadPort {

    @Override
    public Optional<Match> loadGame(UUID id) {
        return Optional.of(TestValues.MATCH);
    }

    @Override
    public List<Match> loadAvailableGames(UUID userId) {
        return List.of();
    }
}
