package be.kdg.battleship.adapters.out.db;

import be.kdg.battleship.adapters.out.db.entities.GameJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;



public interface SpringDataGameRepository extends JpaRepository<GameJpaEntity, UUID> {


    public List<GameJpaEntity> findAllByPlayer1IdEqualsOrPlayer2IdEquals(UUID player1Id, UUID player2Id);
}
