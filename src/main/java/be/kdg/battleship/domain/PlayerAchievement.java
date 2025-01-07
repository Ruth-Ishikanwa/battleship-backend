package be.kdg.battleship.domain;

import java.util.UUID;

public class PlayerAchievement {
    private UUID playerId;

    private String name;

    private String description;

    public PlayerAchievement(UUID playerId, String name, String description) {
        this.playerId = playerId;
        this.name = name;
        this.description = description;
    }

    public UUID getPlayerId() {
        return playerId;
    }

    public void setPlayerId(UUID playerId) {
        this.playerId = playerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "PlayerAchievement{" +
                "playerId=" + playerId +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
