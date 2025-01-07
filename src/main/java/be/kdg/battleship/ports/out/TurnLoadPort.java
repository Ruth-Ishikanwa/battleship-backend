package be.kdg.battleship.ports.out;

import be.kdg.battleship.adapters.out.db.entities.TurnJpaEntity;
import be.kdg.battleship.domain.Turn;

import java.util.List;
import java.util.UUID;

public interface TurnLoadPort {

    List<Turn> loadTurnsByMatchIdAndPlayerId(UUID matchId, UUID playerId);
}
