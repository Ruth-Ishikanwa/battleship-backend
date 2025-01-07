package be.kdg.battleship.adapters.out.db;

import be.kdg.battleship.adapters.out.db.entities.GameJpaEntity;
import be.kdg.battleship.adapters.out.db.entities.TurnJpaEntity;
import be.kdg.battleship.domain.Match;
import be.kdg.battleship.domain.Turn;
import be.kdg.battleship.ports.out.TurnTakenPort;
import be.kdg.battleship.ports.out.TurnLoadPort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class TurnDbAdapter implements TurnTakenPort, TurnLoadPort {
    private final TurnRepository turnRepository;
    private final SpringDataGameRepository matchRepository;

    public TurnDbAdapter(TurnRepository turnRepository, SpringDataGameRepository matchRepository) {
        this.turnRepository = turnRepository;
        this.matchRepository = matchRepository;
    }

    @Override
    public void turnTaken( Turn turn) {
        Match match = turn.getMatch();
        Optional<GameJpaEntity> gameJpaEntityOptional = matchRepository.findById(match.getId());
        gameJpaEntityOptional.ifPresent(gameJpaEntity -> turnRepository.save(new TurnJpaEntity(
                turn.getId(),
                gameJpaEntity,
                turn.getPlayerId(),
                turn.getDateTime(),
                turn.getPointsEarned()
        )));
    }

    @Override
    public List<Turn> loadTurnsByMatchIdAndPlayerId(UUID matchId, UUID playerId) {

        return turnRepository.findAllByMatch_IdAndPlayerId(matchId, playerId)
                .stream()
                .map(turnJpaEntity ->
                        new Turn(turnJpaEntity.getPlayerId(),
                                turnJpaEntity.getDateTime(),
                                turnJpaEntity.getPointsEarned()))
                .toList();
    }
}
