package be.kdg.battleship.ports.in;

import be.kdg.battleship.domain.Game;

public interface SeeGameStatusUseCase {
    public Game seeGameStatus(SeeGameStatusCommand command);
}
