package be.kdg.battleship.core;

import be.kdg.battleship.ports.out.MatchEndedPort;
import be.kdg.battleship.ports.out.MatchUpdatePort;
import be.kdg.battleship.ports.out.TurnTakenPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

class DefaultTakeTurnUseCaseStubbingTest {

    private DefaultTakeTurnUseCase sut;
    private MatchLoadPortStub gameLoadPort;
    private  ShipUpdatePortStub shipUpdatePort;
    private  ShipLoadPortStub shipLoadPort;
    private List<MatchUpdatePort> matchUpdatePorts;
    private TurnTakenPort turnTakenPort;
    private MatchEndedPort matchEndedPort;

    @BeforeEach
    void setup(){
        gameLoadPort = new MatchLoadPortStub();
        shipUpdatePort = new ShipUpdatePortStub();
        shipLoadPort = new ShipLoadPortStub();
        matchUpdatePorts = List.of(new MatchUpdatePortStub());
        turnTakenPort = null; //TODO
        matchEndedPort = null; // TODO
        sut = new DefaultTakeTurnUseCase(gameLoadPort, shipUpdatePort, shipLoadPort, matchUpdatePorts, turnTakenPort, matchEndedPort);
    }

    @Test
    void shouldHitShip() {

    }
}