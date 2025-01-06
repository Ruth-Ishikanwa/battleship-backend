package be.kdg.battleship.adapters.out.ampq.events;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record MatchEndedEvent(UUID matchId, LocalDateTime endDateTime, List<PlayerMatchOutcome> playerMatchOutcomes) {
}
