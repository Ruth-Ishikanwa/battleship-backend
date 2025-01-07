package be.kdg.battleship.adapters.out.db.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(catalog="battleship", name="turns")
public class TurnJpaEntity {

    @Id
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "match_id")
    private GameJpaEntity match;

    private UUID playerId;

    private LocalDateTime dateTime;
    private int pointsEarned;

    public TurnJpaEntity() {
    }

    public TurnJpaEntity(UUID id, GameJpaEntity match, UUID playerId, LocalDateTime dateTime, int pointsEarned) {
        this.id = id;
        this.match = match;
        this.playerId = playerId;
        this.dateTime = dateTime;
        this.pointsEarned = pointsEarned;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public GameJpaEntity getMatch() {
        return match;
    }

    public void setMatch(GameJpaEntity match) {
        this.match = match;
    }

    public UUID getPlayerId() {
        return playerId;
    }

    public void setPlayerId(UUID playerId) {
        this.playerId = playerId;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public int getPointsEarned() {
        return pointsEarned;
    }

    public void setPointsEarned(int pointsEarned) {
        this.pointsEarned = pointsEarned;
    }
}
