package be.kdg.battleship.ports.out;

import be.kdg.battleship.domain.Game;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface GameLoadPort {

    public Optional<Game> loadGame(UUID id);

    public List<Game> loadAvailableGames(UUID userId);
}
