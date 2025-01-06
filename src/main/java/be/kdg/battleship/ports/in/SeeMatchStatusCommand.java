package be.kdg.battleship.ports.in;

import java.util.UUID;

public record SeeMatchStatusCommand(UUID gameId, UUID playerId) {
}
