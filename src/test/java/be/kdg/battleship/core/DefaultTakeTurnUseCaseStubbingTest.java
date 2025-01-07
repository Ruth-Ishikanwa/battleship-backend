package be.kdg.battleship.core;

import be.kdg.battleship.domain.*;
import be.kdg.battleship.exceptions.MatchNotFoundException;
import be.kdg.battleship.exceptions.TurnForbiddenException;
import be.kdg.battleship.ports.in.TakeTurnCommand;
import be.kdg.battleship.ports.out.MatchEndedPort;
import be.kdg.battleship.ports.out.PlayerAchievementAssessor;
import be.kdg.battleship.ports.out.PlayerAchievementCreatedPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static be.kdg.battleship.core.TestValues.*;
import static org.junit.jupiter.api.Assertions.*;

class DefaultTakeTurnUseCaseStubbingTest {

    private DefaultTakeTurnUseCase sut;
    private MatchLoadPortStub gameLoadPort;
    private  ShipUpdatePortStub shipUpdatePort;
    private  ShipLoadPortStub shipLoadPort;
    private MatchUpdatePortStub matchUpdatePort;
    private TurnTakenPortStub turnTakenPort;
    private MatchEndedPort matchEndedPort;
    private PlayerAchievementAssessorStub playerAchievementAssessor;
    private PlayerAchievementCreatedPortStub playerAchievementCreatedPort;

    @BeforeEach
    void setup(){
        gameLoadPort = new MatchLoadPortStub();
        shipUpdatePort = new ShipUpdatePortStub();
        shipLoadPort = new ShipLoadPortStub();
        matchUpdatePort = new MatchUpdatePortStub();
        turnTakenPort = new TurnTakenPortStub();
        matchEndedPort = new MatchEndedPortStub();
        playerAchievementAssessor = new PlayerAchievementAssessorStub();
        playerAchievementCreatedPort = new PlayerAchievementCreatedPortStub();
        sut = new DefaultTakeTurnUseCase(
                gameLoadPort,
                shipUpdatePort,
                shipLoadPort,
                matchUpdatePort,
                List.of(turnTakenPort),
                matchEndedPort,
                playerAchievementAssessor,
                playerAchievementCreatedPort
        );
    }

    @Test
    void hittingOccupiedCellWithUnsunkShipShouldUpdateCellStatusToHitAndShipShouldBeHit() {
        // ARRANGE
        Match match = new Match(MATCH_ID, PLAYER1_ID, PLAYER2_ID);
        gameLoadPort.setMatch(match);
        UUID opponentID = match.getCurrentPlayerId().equals(match.getPlayer1Id()) ? match.getPlayer2Id() : match.getPlayer1Id();
        Board opponentBoard =match.getBoardByPlayerId(opponentID);
        Optional<Cell> occupiedCellOptional = Arrays.stream(opponentBoard.getCells())
                .flatMap(Arrays::stream) // Flatten to Stream<Cell>
                .filter(cell -> cell.isOccupied() && !cell.isHit()) // Get a cell with a ship in it, not hit yet
                .findFirst();
        assertTrue(occupiedCellOptional.isPresent());


        Cell occupiedCell = occupiedCellOptional.get();
        UUID shipId = occupiedCell.getShipId();
        Optional<Ship> shipToAttackOptional = opponentBoard.getShips().stream().filter((ship -> ship.getId().equals(shipId))).findFirst();
        assertTrue(shipToAttackOptional.isPresent());

        Ship ship = shipToAttackOptional.get();
        int numberOfHitsBeforeAttack = ship.getNumHits();

        shipLoadPort.setShip(ship);

        // ACT
        int attackX = occupiedCell.getxCoordinate();
        int attackY = occupiedCell.getyCoordinate();
        sut.takeTurn(new TakeTurnCommand(match.getCurrentPlayerId(), MATCH_ID, attackX,attackY));

        // ASSERT
        // Ship has 1 more hit after being attacked
        assertEquals( numberOfHitsBeforeAttack+1, shipUpdatePort.getShip().getNumHits());

        // Cell now has status "hit"
        assertEquals(matchUpdatePort
                        .getGame()
                        .getBoardByPlayerId(opponentID)
                        .getCells()[attackY][attackX]
                        .getHitStatus(),
                HitStatus.HIT);
    }

    @Test
    void takingTurnShouldFailForNonExistentMatch() {
        assertThrows(MatchNotFoundException.class, () -> {
            sut.takeTurn(new TakeTurnCommand(PLAYER1_ID, UUID.randomUUID(), 1,1));
        });
    }

    @Test
    void takingTurnShouldFailWhenNotPlayersTurn() {
        Match match = new Match(MATCH_ID, PLAYER1_ID, PLAYER2_ID);
        gameLoadPort.setMatch(match);
        UUID notCurrentPlayerId = match.getCurrentPlayerId().equals(match.getPlayer1Id()) ? match.getPlayer2Id() : match.getPlayer1Id();
        assertThrows(TurnForbiddenException.class, () -> {
            sut.takeTurn(new TakeTurnCommand(notCurrentPlayerId, MATCH_ID, 1,1));
        });
    }

    @Test
    void hittingEmptyCellShouldChangeCellStatusToMiss() {
        Match match = new Match(MATCH_ID, PLAYER1_ID, PLAYER2_ID);

        gameLoadPort.setMatch(match);
        UUID opponentID = match.getCurrentPlayerId().equals(match.getPlayer1Id()) ? match.getPlayer2Id() : match.getPlayer1Id();
        Board opponentBoard =match.getBoardByPlayerId(opponentID);
        Optional<Cell> emptyCellOptional = Arrays.stream(opponentBoard.getCells())
                .flatMap(Arrays::stream) // Flatten to Stream<Cell>
                .filter(cell -> !cell.isOccupied()) // Get an empty cell
                .findFirst();
        assertTrue(emptyCellOptional.isPresent());
        Cell emptyCell = emptyCellOptional.get();

        int emptyCellX = emptyCell.getxCoordinate();
        int emptyCellY = emptyCell.getyCoordinate();

        sut.takeTurn(new TakeTurnCommand(match.getCurrentPlayerId(), MATCH_ID, emptyCellX,emptyCellY));

        // Cell now has status "miss"
        assertEquals(matchUpdatePort
                        .getGame()
                        .getBoardByPlayerId(opponentID)
                        .getCells()[emptyCellY][emptyCellX]
                        .getHitStatus(),
                HitStatus.MISS);
    }


    @Test
    void sinkingPlayersLastShipShouldEndMatch() {
        // ARRANGE
        Match nearlyFinishedMatch = TestValues.player2NearlyDefeatedMatch();
        System.out.println(nearlyFinishedMatch);
        gameLoadPort.setMatch(nearlyFinishedMatch);

        Board player2Board =nearlyFinishedMatch.getBoardByPlayerId(PLAYER2_ID);
        Optional<Cell> occupiedCellOptional = Arrays.stream(player2Board.getCells())
                .flatMap(java.util.Arrays::stream) // Flatten to Stream<Cell>
                .filter(cell -> cell.isOccupied() && !cell.isHit()) // Get a cell with a ship in it
                .findFirst();
        assertTrue(occupiedCellOptional.isPresent());


        Cell occupiedCell = occupiedCellOptional.get();
        UUID shipId = occupiedCell.getShipId();
        Optional<Ship> shipToAttackOptional = player2Board.getShips().stream().filter((ship -> ship.getId().equals(shipId))).findFirst();
        assertTrue(shipToAttackOptional.isPresent());

        Ship ship = shipToAttackOptional.get();
        int numberOfHitsBeforeAttack = ship.getNumHits();
        shipLoadPort.setShip(ship);

        // ACT
        int attackX = occupiedCell.getxCoordinate();
        int attackY = occupiedCell.getyCoordinate();
        sut.takeTurn(new TakeTurnCommand(PLAYER1_ID, nearlyFinishedMatch.getId(), attackX,attackY));

        // ASSERT
        // Ship has 1 more hit after being attacked
        assertEquals( numberOfHitsBeforeAttack+1, shipUpdatePort.getShip().getNumHits());

        // Ship is sunk
        assertEquals(shipUpdatePort.getShip().getStatus(), ShipStatus.SUNK);

        // Game is now over
        assertTrue(matchUpdatePort.getGame().isOver());

        // Player 2's ships are all sunk
        assertTrue(matchUpdatePort.getGame().getBoardByPlayerId(PLAYER2_ID).allShipsSunk());

        // Player 1's ships are not all sunk
        assertFalse(matchUpdatePort.getGame().getBoardByPlayerId(PLAYER1_ID).allShipsSunk());
    }
}