package be.kdg.battleship.adapters.in.web.dtos;

import be.kdg.battleship.domain.HitStatus;

import java.util.UUID;

public class CellDto {
    private UUID id;
    private CoordinatesDto coordinates;
    private HitStatus hitStatus;
    private UUID shipId;
    public CellDto(UUID id, CoordinatesDto coordinates, HitStatus hitStatus, UUID shipId) {
        this.id = id;
        this.coordinates = coordinates;
        this.hitStatus = hitStatus;
        this.shipId = shipId;
    }

    public CellDto() {
    }


    public HitStatus getHitStatus() {
        return hitStatus;
    }

    public void setHitStatus(HitStatus hitStatus) {
        this.hitStatus = hitStatus;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public CoordinatesDto getCoordinates() {
        return coordinates;
    }

    public void setCoordinates(CoordinatesDto coordinates) {
        this.coordinates = coordinates;
    }

    public UUID getShipId() {
        return shipId;
    }

    public void setShipId(UUID shipId) {
        this.shipId = shipId;
    }
}
