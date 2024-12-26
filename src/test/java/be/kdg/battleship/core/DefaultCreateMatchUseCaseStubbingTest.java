package be.kdg.battleship.core;

import be.kdg.battleship.ports.in.StartGameCommand;
import be.kdg.battleship.ports.out.GameCreatedPort;
import be.kdg.battleship.ports.out.GameLoadPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static be.kdg.battleship.core.TestValues.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

class DefaultCreateMatchUseCaseStubbingTest {
    private  List<GameCreatedPort> gameCreatedPortList;
    private  GameLoadPort gameLoadPort;
    private DefaultCreateMatchUseCase sut;

    @BeforeEach
    void setup() {
        gameLoadPort = new NewGameLoadPortStub();
        gameCreatedPortList = List.of(new GameCreatedStub());
        sut = new DefaultCreateMatchUseCase(gameCreatedPortList, gameLoadPort);
    }

    @Test
    void newGameShouldBeCreated() {
        sut.createGame(new StartGameCommand(PLAYER1_ID, PLAYER2_ID, MATCH_ID));
        GameCreatedStub gameCreatedStub = (GameCreatedStub) gameCreatedPortList.getFirst();

        assertEquals(PLAYER1_ID, gameCreatedStub.getGame().getPlayer1Id() );
        assertEquals(PLAYER2_ID, gameCreatedStub.getGame().getPlayer2Id());
        assertEquals(MATCH_ID, gameCreatedStub.getGame().getId());
    }
}