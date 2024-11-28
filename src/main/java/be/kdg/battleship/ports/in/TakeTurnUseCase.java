package be.kdg.battleship.ports.in;

import be.kdg.battleship.domain.Game;

public interface TakeTurnUseCase {

    public Game takeTurn(TakeTurnCommand command);
}
