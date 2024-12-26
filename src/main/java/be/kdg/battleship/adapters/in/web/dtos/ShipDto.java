package be.kdg.battleship.adapters.in.web.dtos;

import be.kdg.battleship.domain.ShipStatus;
import be.kdg.battleship.domain.ShipType;

import java.util.List;
import java.util.UUID;

public class ShipDto {
    private UUID id;
    private ShipType type;
    private ShipStatus status;
    private int numHits;
    private List<CoordinatesDto> coordinates;

    public ShipDto(UUID id, ShipType type, ShipStatus status, int numHits) {
        this.id = id;
        this.type = type;
        this.status = status;
        this.numHits = numHits;

    }

    public ShipDto() {
    }

    public ShipType getType() {
        return type;
    }

    public void setType(ShipType type) {
        this.type = type;
    }

    public ShipStatus getStatus() {
        return status;
    }

    public void setStatus(ShipStatus status) {
        this.status = status;
    }

    public int getNumHits() {
        return numHits;
    }

    public void setNumHits(int numHits) {
        this.numHits = numHits;
    }

    public List<CoordinatesDto> getCoordinates() {
        return coordinates;
    }

    public void setCoordinates(List<CoordinatesDto> coordinates) {
        this.coordinates = coordinates;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }
}
