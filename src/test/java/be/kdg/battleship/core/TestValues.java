package be.kdg.battleship.core;

import be.kdg.battleship.domain.Match;
import be.kdg.battleship.domain.Ship;
import be.kdg.battleship.domain.ShipType;
import be.kdg.battleship.domain.Turn;

import java.util.UUID;

public class TestValues {

    public static final UUID PLAYER1_ID = UUID.randomUUID();
    public static final UUID PLAYER2_ID = UUID.randomUUID();
    public static final UUID MATCH_ID = UUID.randomUUID();
    public static final UUID SHIP_ID = UUID.randomUUID();
    public static final ShipType shipType = ShipType.BATTLESHIP;
    public static final int ATTACK_X = 3;
    public static final int ATTACK_Y = 5;

    public static final Match MATCH = new Match(MATCH_ID, PLAYER1_ID, PLAYER2_ID); // Assuming Match has a constructor for ID.
    public static final Ship SHIP = new Ship(shipType); // Assuming Ship has a constructor for ID.
    public static final Turn TURN = new Turn(PLAYER1_ID, ATTACK_X, ATTACK_Y);
}
