package be.kdg.battleship.ports.in;

import be.kdg.battleship.domain.Match;

public interface CreateMatchUseCase {
    public Match createGame(StartGameCommand command);
}
