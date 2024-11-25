package be.kdg.battleship.ports.in;

import java.util.UUID;

public record TakeTurnCommand (UUID playerId, UUID gameId, int attackX, int attackY) {
}
