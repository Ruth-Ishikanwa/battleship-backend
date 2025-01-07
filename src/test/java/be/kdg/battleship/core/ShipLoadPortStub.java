package be.kdg.battleship.core;

import be.kdg.battleship.domain.Ship;
import be.kdg.battleship.ports.out.ShipLoadPort;
import be.kdg.battleship.ports.out.ShipUpdatePort;

import java.util.Optional;
import java.util.UUID;

public class ShipLoadPortStub implements ShipLoadPort {

    private Ship ship;



    @Override
    public Optional<Ship> loadShipById(UUID id) {
        if (ship != null && ship.getId().equals(id)){
            return Optional.of(ship);
        }
        return Optional.empty();
    }

    public Ship getShip() {
        return ship;
    }

    public void setShip(Ship ship) {
        this.ship = ship;
    }
}
