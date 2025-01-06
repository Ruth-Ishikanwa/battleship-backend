package be.kdg.battleship.adapters.out.ampq.events;

import java.time.LocalDateTime;
import java.util.UUID;

public record MatchCreatedEvent(UUID player1Id, UUID player2Id, UUID matchId, LocalDateTime createdDateTime, String gameName) {
}
