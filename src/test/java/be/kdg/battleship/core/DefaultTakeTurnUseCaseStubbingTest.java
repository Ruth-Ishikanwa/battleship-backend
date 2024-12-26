package be.kdg.battleship.core;

import be.kdg.battleship.ports.out.GameLoadPort;
import be.kdg.battleship.ports.out.GameUpdatePort;
import be.kdg.battleship.ports.out.ShipLoadPort;
import be.kdg.battleship.ports.out.ShipUpdatePort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

class DefaultTakeTurnUseCaseStubbingTest {

    private DefaultTakeTurnUseCase sut;
    private  GameLoadPortStub gameLoadPort;
    private  ShipUpdatePortStub shipUpdatePort;
    private  ShipLoadPortStub shipLoadPort;
    private List<GameUpdatePort> gameUpdatePorts;


    @BeforeEach
    void setup(){
        gameLoadPort = new GameLoadPortStub();
        shipUpdatePort = new ShipUpdatePortStub();
        shipLoadPort = new ShipLoadPortStub();
        gameUpdatePorts = List.of(new GameUpdatePortStub());
        sut = new DefaultTakeTurnUseCase(gameLoadPort, shipUpdatePort, shipLoadPort, gameUpdatePorts);
    }

    @Test
    void shouldHitShip() {

    }
}