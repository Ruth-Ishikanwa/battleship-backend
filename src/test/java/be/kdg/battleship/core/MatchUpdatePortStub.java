package be.kdg.battleship.core;

import be.kdg.battleship.domain.Match;
import be.kdg.battleship.ports.out.MatchUpdatePort;

public class MatchUpdatePortStub implements MatchUpdatePort {
    private Match match;

    @Override
    public Match matchUpdated(Match match) {
        this.match = match;
        return this.match;
    }

    public Match getGame() {
        return match;
    }

    public void setGame(Match match) {
        this.match = match;
    }
}
