package be.kdg.battleship.adapters.out.db;

import be.kdg.battleship.adapters.out.db.entities.ShipJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface SpringDataShipRepository extends JpaRepository<ShipJpaEntity, UUID> {
    public List<ShipJpaEntity> findByBoard_Id(UUID boardId);
}
