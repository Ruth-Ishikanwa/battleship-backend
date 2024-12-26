package be.kdg.battleship.ports.out;

import be.kdg.battleship.domain.Board;
import be.kdg.battleship.domain.Ship;

public interface ShipUpdatePort {
    public void updateShip(Ship ship);
}
