package be.kdg.battleship.ports.in;

import java.util.UUID;

public record SeeGameStatusCommand(UUID gameId, UUID playerId) {
}
