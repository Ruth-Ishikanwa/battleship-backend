package be.kdg.battleship.core;

import be.kdg.battleship.domain.Match;
import be.kdg.battleship.ports.out.MatchUpdatePort;

public class MatchUpdatePortStub implements MatchUpdatePort {
    private Match match;

    @Override
    public void matchUpdated(Match match) {
        this.match = match;
    }

    public Match getGame() {
        return match;
    }

    public void setGame(Match match) {
        this.match = match;
    }
}
