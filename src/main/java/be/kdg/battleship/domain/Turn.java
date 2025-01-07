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
    private Match match;

    public Turn(UUID playerId, LocalDateTime dateTime, int pointsEarned) {
        this.playerId = playerId;
        this.dateTime = dateTime;
        this.pointsEarned = pointsEarned;
    }

    public Turn(UUID playerId, int attackX, int attackY, Match match) {
        this.id= UUID.randomUUID();
        this.playerId = playerId;
        this.attackX = attackX;
        this.attackY = attackY;
        this.dateTime = LocalDateTime.now();
        this.pointsEarned = 0;
        this.match = match;
    }

    public Turn(UUID id, UUID playerId, int attackX, int attackY, LocalDateTime dateTime, Match match) {
        this.id = id;
        this.playerId = playerId;
        this.attackX = attackX;
        this.attackY = attackY;
        this.dateTime = dateTime;
        this.match = match;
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

    public void setId(UUID id) {
        this.id = id;
    }

    public void setPlayerId(UUID playerId) {
        this.playerId = playerId;
    }

    public void setAttackX(int attackX) {
        this.attackX = attackX;
    }

    public void setAttackY(int attackY) {
        this.attackY = attackY;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public Match getMatch() {
        return match;
    }

    public void setMatch(Match match) {
        this.match = match;
    }

    @Override
    public String toString() {
        return "Turn{" +
                "id=" + id +
                ", playerId=" + playerId +
                ", attackX=" + attackX +
                ", attackY=" + attackY +
                ", dateTime=" + dateTime +
                ", cell=" + cell +
                ", pointsEarned=" + pointsEarned +
                ", match=" + match +
                '}';
    }
}
