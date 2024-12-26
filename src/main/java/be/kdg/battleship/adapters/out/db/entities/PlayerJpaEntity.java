package be.kdg.battleship.adapters.out.db.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(catalog = "battleship", name="players")
public class PlayerJpaEntity {

    @Id
    private UUID id;

    private String username;

    public PlayerJpaEntity() {
    }

    public PlayerJpaEntity(UUID id, String username) {
        this.id = id;
        this.username = username;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
