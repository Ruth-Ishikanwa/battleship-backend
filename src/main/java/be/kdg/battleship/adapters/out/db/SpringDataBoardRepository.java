package be.kdg.battleship.adapters.out.db;

import be.kdg.battleship.adapters.out.db.entities.BoardJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface SpringDataBoardRepository extends JpaRepository<BoardJpaEntity, UUID> {
    Optional<BoardJpaEntity> findBoardJpaEntityByPlayerIdAndGame_Id(UUID playerId, UUID gameId);
}
