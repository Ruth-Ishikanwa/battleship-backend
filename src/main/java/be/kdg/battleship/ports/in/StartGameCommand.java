package be.kdg.battleship.ports.in;

import java.util.UUID;

public record StartGameCommand(UUID player1Id, UUID player2Id, UUID matchId) {
}
