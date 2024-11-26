package be.kdg.battleship.domain;

import java.util.*;

public class Board {
    private UUID id;
    private Cell[][] cells;
    private List<Ship> ships = new ArrayList<>();
    private final int boardLength;
    private static final Random RANDOM = new Random();


    public Board( int boardLength) {
        this.id = UUID.randomUUID();
        this.boardLength = boardLength;
        this.cells = new Cell[boardLength][boardLength];
        ships.add(new Ship(ShipType.CARRIER));
        ships.add(new Ship(ShipType.BATTLESHIP));
        ships.add(new Ship(ShipType.CRUISER));
        ships.add(new Ship(ShipType.DESTROYER));
        initializeCells();
        randomizeShips();
    }

    public Board( UUID id, int boardLength, List<Ship> ships, Cell[][] cells) {
        this.boardLength = boardLength;
        this.ships = ships;
        this.cells = cells;
        this.id = id;
    }

    public void initializeCells() {
        for (int i = 0; i < cells.length; i++) {
            for (int j = 0; j < cells[i].length; j++) {
                cells[i][j] = new Cell(j, i);
            }
        }
    }


    public boolean spacesAreAvailable(boolean vertical, int xCoord, int yCoord, int shipLength) {
        boolean isFree = true;
        if (vertical) {
            for (int currentCol = yCoord; currentCol < yCoord + shipLength; currentCol++) {
                if (cells[currentCol][xCoord].isOccupied()) {
                    //System.out.println("Neighbors found, " + x + ", " + m);
                    isFree = false;
                    break;
                }
            }
        } else {
            for (int currentRow = xCoord; currentRow < xCoord + shipLength; currentRow++) {
                if (cells[yCoord][currentRow].isOccupied()) {
                    //System.out.println("Neighbors found, " + n + ", " + y);
                    isFree = false;
                    break;
                }
            }
        }
        return isFree;
    }


    void placeShip(int xCoord, int yCoord, boolean vertical, Ship ship) {
        int shipLength = ship.getLength();
        Cell[] shipCells = new Cell[ship.getLength()];
        for (int j = 0; j < shipLength; j++) {
            Cell cell = cells[yCoord][xCoord];
            cell.setOccupied();
            cell.setShip(ship);
            shipCells[j] = cell;
            if (vertical) {
                yCoord++;
            } else {
                xCoord++;
            }
        }
        ship.setCells(shipCells);
    }

    public int[] getStartingCoordinates(int shipLength, boolean vertical) {
        // start point of the ship and direction
        int xCoord = RANDOM.nextInt(cells.length);
        int yCoord = RANDOM.nextInt(cells.length);


        //System.out.println("Start point: " + x + ", " + y + "; dir: " + (vertical ? "VERTICAL" : "HORIZONTAL"));

        // correct start point so that the ship could fit in the field
        if (vertical) {
            if (yCoord + shipLength > cells.length) {
                yCoord -= shipLength;
            }
        } else if (xCoord + shipLength > cells.length) {
            xCoord -= shipLength;
        }

        int[] coords = new int[2];
        coords[0] = xCoord;
        coords[1] = yCoord;
        return coords;

    }

    public void showBoard() {
        // build char map
        char[][] map = new char[boardLength][boardLength];
        for (int i = 0; i < boardLength; i++) {
            for (int j = 0; j < boardLength; j++) {
                char cellChar = cells[i][j].getChar();
                map[i][j] = cellChar;
            }
        }
        // print map
        Arrays.stream(map)
                .forEach(m -> System.out.println(Arrays.toString(m).replace(",", "")));
    }

    public void randomizeShips() {
        ships.forEach(ship -> {
            int shipLength = ship.getLength();

            boolean spacesAreAvailable = false;
            while (!spacesAreAvailable) {
                boolean vertical = RANDOM.nextBoolean();
                int[] coords = getStartingCoordinates(shipLength, vertical);
                int xCoord = coords[0];
                int yCoord = coords[1];
                spacesAreAvailable = this.spacesAreAvailable(vertical, xCoord, yCoord, shipLength);
                if (spacesAreAvailable) {
                    this.placeShip(xCoord, yCoord, vertical, ship);
                }
            }
        });
    }


    public Turn takeTurn(Turn turn){
        Cell cell = cells[turn.getAttackY()][turn.getAttackX()];
        cell.hit();
        return turn;
    }

    public boolean allShipsSunk() {
        return ships.stream().allMatch(Ship::isSunk);
    }

    public UUID getId() {
        return id;
    }



    public Cell[][] getCells() {
        return cells;
    }



    public List<Ship> getShips() {
        return ships;
    }


    public int getBoardLength() {
        return boardLength;
    }
}
