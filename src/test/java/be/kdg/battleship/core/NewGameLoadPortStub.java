package be.kdg.battleship.core;

import be.kdg.battleship.domain.Game;
import be.kdg.battleship.ports.out.GameLoadPort;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

// Returns nothing to test creation of new game
public class NewGameLoadPortStub implements GameLoadPort {
    @Override
    public Optional<Game> loadGame(UUID id) {
        return Optional.empty();
    }

    @Override
    public List<Game> loadAvailableGames(UUID userId) {
        return List.of();
    }
}
