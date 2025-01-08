package be.kdg.battleship.core;

import be.kdg.battleship.ports.in.StartGameCommand;
import be.kdg.battleship.ports.out.MatchCreatedPort;
import be.kdg.battleship.ports.out.MatchLoadPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static be.kdg.battleship.core.TestValues.*;
import static org.junit.jupiter.api.Assertions.*;

class DefaultCreateMatchUseCaseStubbingTest {
    private  List<MatchCreatedPort> matchCreatedPortList;
    private MatchLoadPort matchLoadPort;
    private DefaultCreateMatchUseCase sut;

    @BeforeEach
    void setup() {
        matchLoadPort = new NewMatchLoadPortStub();
        matchCreatedPortList = List.of(new MatchCreatedStub());
        sut = new DefaultCreateMatchUseCase(matchCreatedPortList, matchLoadPort);
    }

    @Test
    void newGameShouldBeCreatedWithBoardsForEachPlayerAndShips() {
        sut.createGame(new StartGameCommand(PLAYER1_ID, PLAYER2_ID, MATCH_ID));
        MatchCreatedStub gameCreatedStub = (MatchCreatedStub) matchCreatedPortList.getFirst();

        assertEquals(PLAYER1_ID, gameCreatedStub.getMatch().getPlayer1Id() );
        assertEquals(PLAYER2_ID, gameCreatedStub.getMatch().getPlayer2Id());
        assertEquals(MATCH_ID, gameCreatedStub.getMatch().getId());
        assertNotNull(gameCreatedStub.getMatch().getBoards().get(PLAYER1_ID));
        assertNotNull(gameCreatedStub.getMatch().getBoards().get(PLAYER2_ID));
        assertFalse(gameCreatedStub.getMatch().getBoards().get(PLAYER1_ID).getShips().isEmpty());
        assertFalse(gameCreatedStub.getMatch().getBoards().get(PLAYER2_ID).getShips().isEmpty());
    }
}