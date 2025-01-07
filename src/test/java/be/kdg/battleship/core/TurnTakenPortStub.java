package be.kdg.battleship.core;

import be.kdg.battleship.domain.Turn;
import be.kdg.battleship.ports.out.TurnTakenPort;

import java.util.UUID;

public class TurnTakenPortStub implements TurnTakenPort {
    private UUID matchId;
    private Turn turn;
    @Override
    public void turnTaken( Turn turn) {
        this.matchId = turn.getMatch().getId();
        this.turn = turn;
    }

    public UUID getMatchId() {
        return matchId;
    }

    public void setMatchId(UUID matchId) {
        this.matchId = matchId;
    }

    public Turn getTurn() {
        return turn;
    }

    public void setTurn(Turn turn) {
        this.turn = turn;
    }
}
