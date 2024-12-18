package be.kdg.battleship.ports.in;

import be.kdg.battleship.domain.Cell;

import java.util.List;
import java.util.UUID;

public interface GetCellsOfShipUseCase {

    List<Cell> getCellsOfShip(UUID shipId);
}
