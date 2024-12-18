package be.kdg.battleship.ports.out;

import be.kdg.battleship.domain.Ship;

import java.util.Optional;
import java.util.UUID;

public interface ShipLoadPort {
    public Optional<Ship> loadShipById(UUID id);
}
