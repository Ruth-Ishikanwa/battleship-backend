package be.kdg.battleship.ports.out;

import be.kdg.battleship.domain.Match;

public interface MatchEndedPort {

    public void matchEnded(Match match);
}
