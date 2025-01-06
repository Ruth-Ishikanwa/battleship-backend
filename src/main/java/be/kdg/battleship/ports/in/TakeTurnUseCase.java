package be.kdg.battleship.ports.in;

import be.kdg.battleship.domain.Match;

public interface TakeTurnUseCase {

    public Match takeTurn(TakeTurnCommand command);
}
