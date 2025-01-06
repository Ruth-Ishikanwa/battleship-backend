package be.kdg.battleship.domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class Turn {
    private UUID id;
    private UUID playerId;
    private int attackX;
    private int attackY;
    private LocalDateTime dateTime;
    private Cell cell;
    private int pointsEarned;

    public Turn(UUID playerId, int attackX, int attackY) {
        this.id= UUID.randomUUID();
        this.playerId = playerId;
        this.attackX = attackX;
        this.attackY = attackY;
        this.dateTime = LocalDateTime.now();
        this.pointsEarned = 0;
    }

    public Turn(UUID id, UUID playerId, int attackX, int attackY, LocalDateTime dateTime) {
        this.id = id;
        this.playerId = playerId;
        this.attackX = attackX;
        this.attackY = attackY;
        this.dateTime = dateTime;
    }

    public UUID getId() {
        return id;
    }

    public UUID getPlayerId() {
        return playerId;
    }

    public int getAttackX() {
        return attackX;
    }

    public int getAttackY() {
        return attackY;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public Cell getCell() {
        return cell;
    }

    public void setCell(Cell cell) {
        this.cell = cell;
    }

    public UUID getAttackedShipId(){
        return cell.getShipId();
    }

    public void incrementPointsEarned(){
        this.pointsEarned++;
    }

    public int getPointsEarned() {
        return pointsEarned;
    }

    public void setPointsEarned(int pointsEarned) {
        this.pointsEarned = pointsEarned;
    }
}
