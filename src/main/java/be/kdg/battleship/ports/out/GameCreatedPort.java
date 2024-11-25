package be.kdg.battleship.ports.out;

import be.kdg.battleship.domain.Game;

public interface GameCreatedPort {

    public Game gameCreated(Game game);
}
