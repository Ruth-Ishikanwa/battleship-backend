package be.kdg.battleship.ports.out;

import be.kdg.battleship.domain.PlayerAchievement;

public interface PlayerAchievementCreatedPort {
    public void playerAchievementCreated(PlayerAchievement playerAchievement);
}
