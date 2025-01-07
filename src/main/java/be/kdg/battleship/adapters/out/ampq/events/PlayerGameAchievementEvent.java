package be.kdg.battleship.adapters.out.ampq.events;

import java.util.UUID;

public record PlayerGameAchievementEvent(UUID playerId, String gameName, String achievementName, String description) {
}
