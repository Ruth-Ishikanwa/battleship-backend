package be.kdg.battleship.core;

import be.kdg.battleship.domain.Game;
import be.kdg.battleship.ports.out.GameLoadPort;
import be.kdg.battleship.ports.out.GameUpdatePort;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class GameLoadPortStub implements GameLoadPort {

    @Override
    public Optional<Game> loadGame(UUID id) {
        return Optional.of(TestValues.GAME);
    }

    @Override
    public List<Game> loadAvailableGames(UUID userId) {
        return List.of();
    }
}
