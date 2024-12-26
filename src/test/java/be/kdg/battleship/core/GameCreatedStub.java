package be.kdg.battleship.core;

import be.kdg.battleship.domain.Game;
import be.kdg.battleship.ports.out.GameCreatedPort;

public class GameCreatedStub implements GameCreatedPort {
    private  Game game;
    @Override
    public Game gameCreated(Game game) {
        this.game= game;
        return game;
    }

    public Game getGame() {
        return game;
    }

    public void setGame(Game game) {
        this.game = game;
    }
}
