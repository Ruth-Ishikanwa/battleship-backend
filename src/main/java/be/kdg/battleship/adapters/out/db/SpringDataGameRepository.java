package be.kdg.battleship.adapters.out.db;

import be.kdg.battleship.adapters.out.db.entities.GameJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataGameRepository extends JpaRepository<GameJpaEntity, UUID> {
}
