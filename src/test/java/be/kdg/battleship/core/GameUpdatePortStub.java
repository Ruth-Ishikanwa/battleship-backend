package be.kdg.battleship.core;

import be.kdg.battleship.domain.Game;
import be.kdg.battleship.ports.out.GameUpdatePort;

public class GameUpdatePortStub implements GameUpdatePort {
    private Game game;

    @Override
    public void updateGame(Game game) {
        this.game = game;
    }

    public Game getGame() {
        return game;
    }

    public void setGame(Game game) {
        this.game = game;
    }
}
