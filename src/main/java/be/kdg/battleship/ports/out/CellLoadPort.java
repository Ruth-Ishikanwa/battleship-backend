package be.kdg.battleship.ports.out;

import be.kdg.battleship.domain.Cell;

import java.util.List;
import java.util.UUID;

public interface CellLoadPort {
    List<Cell> loadCellsByShipId(UUID shipId);
}
