package be.kdg.battleship.ports.in;

import java.util.UUID;

public record SeeAvailableGamesCommand(UUID userId) {
}
