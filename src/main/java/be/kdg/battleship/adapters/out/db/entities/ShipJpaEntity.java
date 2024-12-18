package be.kdg.battleship.adapters.out.db.entities;

import be.kdg.battleship.domain.ShipStatus;
import be.kdg.battleship.domain.ShipType;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(catalog="battleship", name="ships")
public class ShipJpaEntity {

    @Id
    private UUID id;

    @ManyToOne
    @JoinColumn(name="board_id")
    private BoardJpaEntity board;

    @Enumerated(value = EnumType.STRING)
    private ShipType type;

    @Enumerated(value = EnumType.STRING)
    private ShipStatus shipStatus;

    @Column(name="number_of_hits")
    private int numHits = 0;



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

    public ShipStatus getShipStatus() {
        return shipStatus;
    }

    public void setShipStatus(ShipStatus shipStatus) {
        this.shipStatus = shipStatus;
    }

    public int getNumHits() {
        return numHits;
    }

    public void setNumHits(int numHits) {
        this.numHits = numHits;
    }

    public BoardJpaEntity getBoard() {
        return board;
    }

    public void setBoard(BoardJpaEntity board) {
        this.board = board;
    }

    public ShipJpaEntity(UUID id, BoardJpaEntity board, ShipType type, ShipStatus shipStatus, int numHits) {
        this.id = id;
        this.board = board;
        this.type = type;
        this.shipStatus = shipStatus;
        this.numHits = numHits;
    }

    public ShipJpaEntity() {
    }

    @Override
    public String toString() {
        return "ShipJpaEntity{" +
                "id=" + id +
                ", board=" + board +
                ", type=" + type +
                ", shipStatus=" + shipStatus +
                ", numHits=" + numHits +
                '}';
    }
}
