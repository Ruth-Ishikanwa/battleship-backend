package be.kdg.battleship.ports.in;

import be.kdg.battleship.domain.Match;

public interface SeeMatchStatusUseCase {
    public Match seeMatchStatus(SeeMatchStatusCommand command);
}
