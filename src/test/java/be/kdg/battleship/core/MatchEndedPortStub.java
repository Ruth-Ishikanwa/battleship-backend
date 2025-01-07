package be.kdg.battleship.core;

import be.kdg.battleship.domain.Match;
import be.kdg.battleship.ports.out.MatchEndedPort;

public class MatchEndedPortStub implements MatchEndedPort {

    private Match match;

    public MatchEndedPortStub() {
    }

    @Override
    public void matchEnded(Match match) {
        this.match = match;
    }

    public Match getMatch() {
        return match;
    }

    public void setMatch(Match match) {
        this.match = match;
    }
}
