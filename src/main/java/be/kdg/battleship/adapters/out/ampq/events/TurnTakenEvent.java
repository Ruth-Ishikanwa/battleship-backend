package be.kdg.battleship.adapters.out.ampq.events;

import java.time.LocalDateTime;
import java.util.UUID;

public record TurnTakenEvent(UUID matchId, UUID playerId, LocalDateTime turnDateTime, int pointsEarned) {
}
