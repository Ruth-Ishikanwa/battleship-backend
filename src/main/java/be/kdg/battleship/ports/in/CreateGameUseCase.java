package be.kdg.battleship.ports.in;

import be.kdg.battleship.domain.Game;

public interface CreateGameUseCase {
    public Game createGame(StartGameCommand command);
}
