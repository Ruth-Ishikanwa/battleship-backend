package be.kdg.battleship.adapters.out.db.entities;

import be.kdg.battleship.domain.HitStatus;
import be.kdg.battleship.domain.OccupiedStatus;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(catalog = "battleship", name = "cells")
public class CellJpaEntity {

    @Id
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "board_id")
    private BoardJpaEntity board;

    @Column(name = "x_coordinate")
    private int xCoord;

    @Column(name = "y_coordinate")
    private int yCoord;

    @Column(name = "ship_id")
    private UUID shipId;

    @Enumerated(value = EnumType.STRING)
    private HitStatus hitStatus;

    @Enumerated(value = EnumType.STRING)
    private OccupiedStatus occupiedStatus;

    public CellJpaEntity() {
    }

    public CellJpaEntity(UUID id, BoardJpaEntity board, int xCoord, int yCoord, UUID shipId, HitStatus hitStatus, OccupiedStatus occupiedStatus) {
        this.id = id;
        this.board = board;
        this.xCoord = xCoord;
        this.yCoord = yCoord;
        this.shipId = shipId;
        this.hitStatus = hitStatus;
        this.occupiedStatus = occupiedStatus;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public BoardJpaEntity getBoard() {
        return board;
    }

    public int getxCoord() {
        return xCoord;
    }

    public int getyCoord() {
        return yCoord;
    }


    public HitStatus getHitStatus() {
        return hitStatus;
    }

    public void setHitStatus(HitStatus status) {
        this.hitStatus = status;
    }

    public OccupiedStatus getOccupiedStatus() {
        return occupiedStatus;
    }

    public UUID getShipId() {
        return shipId;
    }

    public void setShipId(UUID shipId) {
        this.shipId = shipId;
    }
}
