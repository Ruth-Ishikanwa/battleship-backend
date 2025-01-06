package be.kdg.battleship.ports.out;

import be.kdg.battleship.domain.Match;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MatchLoadPort {

    public Optional<Match> loadGame(UUID id);

    public List<Match> loadAvailableGames(UUID userId);
}
