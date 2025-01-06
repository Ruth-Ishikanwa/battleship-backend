package be.kdg.battleship.ports.out;

import be.kdg.battleship.domain.Match;

public interface MatchCreatedPort {

    public Match matchCreated(Match match);
}
