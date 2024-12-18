package be.kdg.battleship.core;

import be.kdg.battleship.domain.Cell;
import be.kdg.battleship.ports.in.GetCellsOfShipUseCase;
import be.kdg.battleship.ports.out.CellLoadPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class DefaultGetCellsOfShipUseCase implements GetCellsOfShipUseCase {
    private final CellLoadPort cellLoadPort;

    public DefaultGetCellsOfShipUseCase(CellLoadPort cellLoadPort) {
        this.cellLoadPort = cellLoadPort;
    }

    public List<Cell> getCellsOfShip(UUID shipId){
        List<Cell> cells = cellLoadPort.loadCellsByShipId(shipId);
        return cells;
    };
}
