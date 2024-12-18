package be.kdg.battleship.core;

import be.kdg.battleship.domain.Ship;
import be.kdg.battleship.ports.out.ShipUpdatePort;

public class ShipUpdatePortStub implements ShipUpdatePort {
    private Ship ship;
    @Override
    public void updateShip(Ship ship) {
        this.ship = ship;
    }

    public Ship getShip() {
        return ship;
    }

    public void setShip(Ship ship) {
        this.ship = ship;
    }
}
