package be.kdg.battleship.core;

import be.kdg.battleship.domain.PlayerAchievement;
import be.kdg.battleship.ports.out.PlayerAchievementCreatedPort;

public class PlayerAchievementCreatedPortStub implements PlayerAchievementCreatedPort {
    private PlayerAchievement playerAchievement;
    @Override
    public void playerAchievementCreated(PlayerAchievement playerAchievement) {
        this.playerAchievement = playerAchievement;

    }

    public PlayerAchievement getPlayerAchievement() {
        return playerAchievement;
    }

    public void setPlayerAchievement(PlayerAchievement playerAchievement) {
        this.playerAchievement = playerAchievement;
    }
}
