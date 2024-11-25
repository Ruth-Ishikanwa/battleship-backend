package be.kdg.battleship.adapters.out.db.entities;

import be.kdg.battleship.domain.Cell;
import be.kdg.battleship.domain.Ship;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(catalog = "battleship", name="boards")
public class BoardJpaEntity {

    @Id
    private UUID id;

    @Column(name="length")
    private int boardLength;

    @Column(name="player_id")
    private UUID playerId;

    @ManyToOne
    @JoinColumn(name="game_id", nullable=false)
    private GameJpaEntity game;


    public BoardJpaEntity() {
    }


    public BoardJpaEntity(UUID id, int boardLength, UUID playerId, GameJpaEntity game) {
        this.id = id;
        this.boardLength = boardLength;
        this.playerId = playerId;
        this.game = game;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public int getBoardLength() {
        return boardLength;
    }

    public void setBoardLength(int boardLength) {
        this.boardLength = boardLength;
    }
}
