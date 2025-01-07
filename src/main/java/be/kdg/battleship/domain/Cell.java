package be.kdg.battleship.domain;

import java.util.UUID;

public class Cell {
    private UUID id;
    private int xCoordinate;
    private int yCoordinate;
    private HitStatus hitStatus;
    private OccupiedStatus occupiedStatus;
    private UUID shipId;

    public UUID getShipId() {
        return shipId;
    }

    public void setShipId(UUID shipId) {
        this.shipId = shipId;
    }

    public Cell(UUID id, int xCoordinate, int yCoordinate, HitStatus hitStatus, OccupiedStatus occupiedStatus, UUID shipId) {
        this.id = id;
        this.xCoordinate = xCoordinate;
        this.yCoordinate = yCoordinate;
        this.hitStatus = hitStatus;
        this.occupiedStatus = occupiedStatus;
        this.shipId = shipId;
    }

    public Cell(int x, int y) {
        this.id = UUID.randomUUID();
        this.hitStatus = HitStatus.UNHIT;
        this.occupiedStatus = OccupiedStatus.EMPTY;
        this.xCoordinate = x;
        this.yCoordinate = y;
    }

    public boolean isOccupied (){
        return occupiedStatus.equals(occupiedStatus.OCCUPIED);
    }

    public void setOccupied() {
        this.occupiedStatus = OccupiedStatus.OCCUPIED;
    }




    private boolean wasAttacked() {
        return this.hitStatus.equals(HitStatus.HIT) || this.hitStatus.equals(HitStatus.MISS) ;
    }



    public boolean hit() {
        if (wasAttacked()){
            return false;
        }
        else if (isOccupied()){
            this.hitStatus = HitStatus.HIT;
        } else {
            this.hitStatus = HitStatus.MISS;
        }
        return true;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public HitStatus getHitStatus() {
        return hitStatus;
    }

    public void setHitStatus(HitStatus hitStatus) {
        this.hitStatus = hitStatus;
    }

    public OccupiedStatus getOccupiedStatus() {
        return occupiedStatus;
    }

    public void setOccupiedStatus(OccupiedStatus occupiedStatus) {
        this.occupiedStatus = occupiedStatus;
    }



    public char getChar() {
        switch (hitStatus){

            case MISS -> {
                return '*';
            }
            case HIT -> {
                return 'X';
            }
            default -> {
                return '.';
            }
        }
    }

    public int getxCoordinate() {
        return xCoordinate;
    }

    public void setxCoordinate(int xCoordinate) {
        this.xCoordinate = xCoordinate;
    }

    public int getyCoordinate() {
        return yCoordinate;
    }

    public void setyCoordinate(int yCoordinate) {
        this.yCoordinate = yCoordinate;
    }

    public boolean isHit() {
        return this.hitStatus.equals(HitStatus.HIT);
    }

    @Override
    public String toString() {
        return "Cell{" +
                "id=" + id +
                ", xCoordinate=" + xCoordinate +
                ", yCoordinate=" + yCoordinate +
                ", hitStatus=" + hitStatus +
                ", occupiedStatus=" + occupiedStatus +
                '}';
    }
}
