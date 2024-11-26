package be.kdg.battleship.adapters.in.web.dtos;

import be.kdg.battleship.domain.Cell;

import java.util.List;
import java.util.UUID;

public class PlayerBoardDto extends BoardDto {


    private List<ShipDto> ships;

    public PlayerBoardDto(boolean isDefeated, List<CellDto> cells, int length, List<ShipDto> ships) {
        super(isDefeated, cells, length);
        this.ships = ships;
    }

    public List<ShipDto> getShips() {
        return ships;
    }

    public void setShips(List<ShipDto> ships) {
        this.ships = ships;
    }
}
