package be.kdg.battleship.adapters.out.ampq.events;

import java.util.UUID;

public record PlayerMatchOutcome(UUID playerId, MatchOutcome outcome) {
}
