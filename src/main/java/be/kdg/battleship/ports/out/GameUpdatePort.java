package be.kdg.battleship.ports.out;

import be.kdg.battleship.domain.Game;
import be.kdg.battleship.domain.Turn;

public interface GameUpdatePort {
    public void updateGame(Game game);
}
