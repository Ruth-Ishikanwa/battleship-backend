package be.kdg.battleship.ports.out;

import be.kdg.battleship.domain.Match;

public interface MatchUpdatePort {
    public Match matchUpdated(Match match);
}
