package be.kdg.battleship.adapters.in.web.dtos;

import be.kdg.battleship.domain.HitStatus;
import be.kdg.battleship.domain.OccupiedStatus;

import java.util.UUID;

public class PlayerCellDto extends CellDto {

    private OccupiedStatus occupiedStatus;

    public PlayerCellDto(UUID id, CoordinatesDto coordinates, HitStatus hitStatus, OccupiedStatus occupiedStatus) {
        super(id, coordinates, hitStatus);
        this.occupiedStatus = occupiedStatus;
    }

    public PlayerCellDto(OccupiedStatus occupiedStatus) {
        this.occupiedStatus = occupiedStatus;
    }
}
