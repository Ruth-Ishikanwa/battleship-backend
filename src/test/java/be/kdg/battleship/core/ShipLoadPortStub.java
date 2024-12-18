package be.kdg.battleship.core;

import be.kdg.battleship.domain.Ship;
import be.kdg.battleship.ports.out.ShipLoadPort;
import be.kdg.battleship.ports.out.ShipUpdatePort;

import java.util.Optional;
import java.util.UUID;

public class ShipLoadPortStub implements ShipLoadPort {
    @Override
    public Optional<Ship> loadShipById(UUID id) {
        return Optional.of(TestValues.SHIP);
    }
}
