package be.kdg.battleship.domain;

import java.util.UUID;

public class Cell {
    private UUID id;
    private HitStatus hitStatus;
    private OccupiedStatus occupiedStatus;
    private Ship ship;

    public Cell(UUID id, HitStatus hitStatus, OccupiedStatus occupiedStatus) {
        this.id = id;
        this.hitStatus = hitStatus;
        this.occupiedStatus = occupiedStatus;
    }

    public Cell() {
        this.id = UUID.randomUUID();
        this.hitStatus = HitStatus.UNHIT;
        this.occupiedStatus = OccupiedStatus.EMPTY;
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

}
