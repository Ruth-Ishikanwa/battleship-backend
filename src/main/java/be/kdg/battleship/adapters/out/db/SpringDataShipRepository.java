package be.kdg.battleship.adapters.out.db;

import be.kdg.battleship.adapters.out.db.entities.ShipJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SpringDataShipRepository extends JpaRepository<ShipJpaEntity, UUID> {
    public List<ShipJpaEntity> findByBoard_Id(UUID boardId);


}
