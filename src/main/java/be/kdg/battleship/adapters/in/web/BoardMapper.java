package be.kdg.battleship.adapters.in.web;

import be.kdg.battleship.adapters.in.web.dtos.*;
import be.kdg.battleship.domain.Board;
import be.kdg.battleship.domain.Cell;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BoardMapper {
    public static BoardDto boardToOpponentBoardDto(Board board) {
        Cell[][] cells = board.getCells();
        List<CellDto> cellList = new ArrayList<>();
        for (int y = 0; y < cells.length; y++) {
            for (int x = 0; x < cells[y].length; x++) {
                Cell cell = cells[y][x];
                cellList.add(new CellDto(
                        cell.getId(),
                        new CoordinatesDto(x, y),
                        cell.getHitStatus())
                );
            }
        }
        return new BoardDto(
                board.allShipsSunk(),
                cellList,
                board.getBoardLength()
        );
    }

    public static PlayerBoardDto boardToPlayerBoard(Board board) {
        Cell[][] cells = board.getCells();
        List<CellDto> cellList = new ArrayList<>();
        for (int y = 0; y < cells.length; y++) {
            for (int x = 0; x < cells[y].length; x++) {
                Cell cell = cells[y][x];
                cellList.add(new CellDto(
                                cell.getId(),
                                new CoordinatesDto(x, y),
                                cell.getHitStatus()
                        )
                );
            }
        }
        return new PlayerBoardDto(
                board.allShipsSunk(),
                cellList,
                board.getBoardLength(),
                board.getShips()
                        .stream()
                        .map(ship -> new ShipDto(
                                        ship.getId(),
                                        ship.getType(),
                                        ship.getStatus(),
                                        ship.getNumHits(),
                                        Arrays.stream(ship.getCells())
                                                .map(cell -> new CoordinatesDto(
                                                        cell.getxCoordinate(),
                                                        cell.getyCoordinate()
                                                )).toList()
                                )
                        )
                        .toList()


        );
    }
}
