package be.kdg.battleship.core;

import be.kdg.battleship.domain.Turn;
import be.kdg.battleship.ports.out.TurnLoadPort;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class TurnLoadPortStub implements TurnLoadPort {
    private List<Turn> turns;



    @Override
    public List<Turn> loadTurnsByMatchIdAndPlayerId(UUID matchId, UUID playerId) {
        return turns.stream().filter(t -> t.getPlayerId().equals(playerId) && t.getMatch().getId().equals(matchId)).toList();
    }

    public List<Turn> getTurns() {
        return turns;
    }

    public void setTurns(List<Turn> turns) {
        this.turns = turns;
    }
}
