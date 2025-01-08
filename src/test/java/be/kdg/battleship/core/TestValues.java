package be.kdg.battleship.core;

import be.kdg.battleship.domain.*;

import java.util.*;

public class TestValues {

    public static final UUID PLAYER1_ID = UUID.randomUUID();
    public static final UUID PLAYER2_ID = UUID.randomUUID();


    public static final UUID MATCH_ID = UUID.randomUUID();

    public static final UUID NEARLY_FINISHED_MATCH_ID = UUID.randomUUID();


    public static Match player2OneShipRemainingWithOneHitLeftMatch() {
        Match NEARLY_FINISHED_MATCH = new Match(NEARLY_FINISHED_MATCH_ID,  PLAYER1_ID, PLAYER2_ID);
        Board board = NEARLY_FINISHED_MATCH.getBoardByPlayerId(PLAYER2_ID);
        List<Cell> occupiedCells = Arrays.stream(board.getCells())
                .flatMap(java.util.Arrays::stream) // Flatten to Stream<Cell>
                .filter(Cell::isOccupied)
                .toList();
        List<Ship> ships = board.getShips();
        int lastCellIndex = occupiedCells.size() -1;
        for (int i = 0; i < occupiedCells.size(); i++) {
            if (i != lastCellIndex) {
                Cell cell = occupiedCells.get(i);  // Get the cell at index i
                cell.hit();
                ships.stream()
                        .filter(ship -> ship.getId().equals(cell.getShipId()))
                        .findFirst()
                        .ifPresent(Ship::hit);
            }
        }
        return NEARLY_FINISHED_MATCH;
    }
}
