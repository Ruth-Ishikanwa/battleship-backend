package be.kdg.battleship.core;

import be.kdg.battleship.domain.Match;
import be.kdg.battleship.ports.out.MatchLoadPort;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

// Returns nothing to test creation of new game
public class NewMatchLoadPortStub implements MatchLoadPort {
    @Override
    public Optional<Match> loadGame(UUID id) {
        return Optional.empty();
    }

    @Override
    public List<Match> loadAvailableGames(UUID userId) {
        return List.of();
    }
}
