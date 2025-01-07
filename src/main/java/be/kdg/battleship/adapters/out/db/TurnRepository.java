package be.kdg.battleship.adapters.out.db;

import be.kdg.battleship.adapters.out.db.entities.PlayerJpaEntity;
import be.kdg.battleship.adapters.out.db.entities.TurnJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TurnRepository extends JpaRepository<TurnJpaEntity, UUID> {

    List<TurnJpaEntity> findAllByMatch_IdAndPlayerId(UUID gameId, UUID playerId);
}
