package be.kdg.battleship.ports.out;

import be.kdg.battleship.domain.Game;

import java.util.Optional;
import java.util.UUID;

public interface GameLoadPort {

    public Optional<Game> loadGame(UUID id);
}
