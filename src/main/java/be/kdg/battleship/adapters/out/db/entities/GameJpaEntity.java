package be.kdg.battleship.adapters.out.db.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(catalog="battleship", name="games")
public class GameJpaEntity {

    @Id
    private UUID id;

    @Column(name="player1_id")
    private UUID player1Id;

    @Column(name="player2_id")
    private UUID player2Id;

    @Column(name="current_player_id")
    private UUID currentPlayerId;


    @Column(name="start_date_time")
    private LocalDateTime startDateTime;

    public GameJpaEntity() {
    }

    public GameJpaEntity(UUID id, UUID player1Id, UUID player2Id, UUID currentPlayerId,  LocalDateTime startDateTime) {
        this.id = id;
        this.player1Id = player1Id;
        this.player2Id = player2Id;
        this.currentPlayerId = currentPlayerId;
        this.startDateTime = startDateTime;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getPlayer1Id() {
        return player1Id;
    }

    public void setPlayer1Id(UUID player1Id) {
        this.player1Id = player1Id;
    }

    public UUID getPlayer2Id() {
        return player2Id;
    }

    public void setPlayer2Id(UUID player2Id) {
        this.player2Id = player2Id;
    }

    public UUID getCurrentPlayerId() {
        return currentPlayerId;
    }

    public void setCurrentPlayerId(UUID current_player_id) {
        this.currentPlayerId = current_player_id;
    }



    public LocalDateTime getStartDateTime() {
        return startDateTime;
    }

    public void setStartDateTime(LocalDateTime startDateTime) {
        this.startDateTime = startDateTime;
    }
}
