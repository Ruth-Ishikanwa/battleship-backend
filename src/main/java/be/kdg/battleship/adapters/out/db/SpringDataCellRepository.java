package be.kdg.battleship.adapters.out.db;

import be.kdg.battleship.adapters.out.db.entities.BoardJpaEntity;
import be.kdg.battleship.adapters.out.db.entities.CellJpaEntity;
import be.kdg.battleship.domain.Cell;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SpringDataCellRepository extends JpaRepository<CellJpaEntity, UUID> {
    public List<CellJpaEntity> findByBoard_Id(UUID boardId);
    public List<CellJpaEntity> findByShip_Id(UUID shipId);
}
