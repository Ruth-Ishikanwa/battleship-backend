package be.kdg.battleship.ports.out;

import be.kdg.battleship.domain.Turn;

import java.util.UUID;

public interface TurnTakenPort {

    public void turnTaken(UUID matchId, Turn turn);
}
