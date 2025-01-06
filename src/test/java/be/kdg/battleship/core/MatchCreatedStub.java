package be.kdg.battleship.core;

import be.kdg.battleship.domain.Match;
import be.kdg.battleship.ports.out.MatchCreatedPort;

public class MatchCreatedStub implements MatchCreatedPort {
    private Match match;
    @Override
    public Match matchCreated(Match match) {
        this.match = match;
        return match;
    }

    public Match getGame() {
        return match;
    }

    public void setGame(Match match) {
        this.match = match;
    }
}
