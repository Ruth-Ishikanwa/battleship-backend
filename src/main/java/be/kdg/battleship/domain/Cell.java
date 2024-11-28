package be.kdg.battleship.domain;

import java.util.UUID;

public class Cell {
    private UUID id;
    private int xCoordinate;
    private int yCoordinate;
    private HitStatus hitStatus;
    private OccupiedStatus occupiedStatus;
    private Ship ship;

    public Cell(UUID id, HitStatus hitStatus, OccupiedStatus occupiedStatus, int x, int y) {
        this.id = id;
        this.hitStatus = hitStatus;
        this.occupiedStatus = occupiedStatus;
        this.xCoordinate = x;
        this.yCoordinate = y;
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

    public void setShip(Ship ship) {
        this.ship = ship;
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
            ship.hit();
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

    public Ship getShip() {
        return ship;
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
