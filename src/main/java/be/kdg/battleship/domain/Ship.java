package be.kdg.battleship.domain;

import be.kdg.battleship.core.DefaultCreateGameUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.UUID;

public class Ship {
    private static final Logger LOGGER = LoggerFactory.getLogger(Ship.class);
    private UUID id;
    private ShipType type;
    private ShipStatus status;
    private int numHits = 0;
    private Cell[] cells;




    public Ship(UUID id, ShipType type, ShipStatus status, int numHits) {
        this.id = id;
        this.type = type;
        this.status = status;
        this.numHits = numHits;
    }

    public Ship(ShipType type) {
        this.id = UUID.randomUUID();
        this.type = type;
        this.status = ShipStatus.AFLOAT;
    }


    public boolean isSunk() {
        return status.equals(ShipStatus.SUNK);
    }


    public int getLength() {
        return type.length;
    }

    public void hit() {
        LOGGER.info("Ship is running hit");
        if (isSunk()){
            return;
        }
        numHits += 1;
        if (numHits == type.length) {
            sink();
        }
        LOGGER.info("Ship state {}", this);

    }

    public void sink(){
        this.status = ShipStatus.SUNK;
    }

    @Override
    public String toString() {
        return "Ship{" +
                "id=" + id +
                ", type=" + type +
                ", status=" + status +
                ", numHits=" + numHits +
                ", cells=" + Arrays.toString(cells) +
                '}';
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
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


    public void setCells(Cell[] cells) {
        this.cells = cells;
    }

    public Cell[] getCells() {
        return cells;
    }
}
