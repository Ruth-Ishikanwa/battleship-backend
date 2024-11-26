package be.kdg.battleship.adapters.out.db;

import be.kdg.battleship.adapters.out.db.entities.BoardJpaEntity;
import be.kdg.battleship.adapters.out.db.entities.CellJpaEntity;
import be.kdg.battleship.adapters.out.db.entities.GameJpaEntity;
import be.kdg.battleship.adapters.out.db.entities.ShipJpaEntity;
import be.kdg.battleship.core.DefaultCreateGameUseCase;
import be.kdg.battleship.domain.Board;
import be.kdg.battleship.domain.Cell;
import be.kdg.battleship.domain.Game;
import be.kdg.battleship.domain.Ship;
import be.kdg.battleship.ports.out.GameCreatedPort;
import be.kdg.battleship.ports.out.GameLoadPort;
import be.kdg.battleship.ports.out.GameUpdatePort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class GameDbAdapter implements GameCreatedPort, GameLoadPort, GameUpdatePort {
    private static final Logger LOGGER = LoggerFactory.getLogger(GameDbAdapter.class);

    private final SpringDataGameRepository gameRepository;
    private final SpringDataCellRepository cellRepository;
    private final SpringDataShipRepository shipRepository;
    private final SpringDataBoardRepository boardRepository;


    public GameDbAdapter(SpringDataGameRepository gameRepository, SpringDataCellRepository cellRepository, SpringDataShipRepository shipRepository, SpringDataBoardRepository boardRepository) {
        this.gameRepository = gameRepository;
        this.cellRepository = cellRepository;
        this.shipRepository = shipRepository;
        this.boardRepository = boardRepository;
    }

    public BoardJpaEntity mapBoardToBoardJpa(GameJpaEntity game, UUID playerId, Board board) {
        return new BoardJpaEntity(board.getId(), board.getBoardLength(), playerId, game);
    }

    public Board mapBoardJpaToBoard(BoardJpaEntity boardJpa) {
        List<ShipJpaEntity> shipJpaEntityList = shipRepository.findByBoard_Id(boardJpa.getId());
        List<Ship> shipList = shipJpaEntityList.stream()
                .map(shipJpaEntity -> new Ship(
                        shipJpaEntity.getId(),
                        shipJpaEntity.getType(),
                        shipJpaEntity.getShipStatus(),
                        shipJpaEntity.getNumHits()
                ))
                .toList();
        List<CellJpaEntity> cellJpaEntityList = cellRepository.findByBoard_Id(boardJpa.getId());
        Cell[][] cellArray = new Cell[boardJpa.getBoardLength()][boardJpa.getBoardLength()];
        cellJpaEntityList.forEach(cellJpaEntity -> {
            Cell cell = new Cell(
                    cellJpaEntity.getId(),
                    cellJpaEntity.getHitStatus(),
                    cellJpaEntity.getOccupiedStatus(),
                    cellJpaEntity.getxCoord(),
                    cellJpaEntity.getyCoord()
            );
            if (cellJpaEntity.getShip() != null) {
                ShipJpaEntity shipJpaEntity = cellJpaEntity.getShip();
                cell.setShip(new Ship(
                        shipJpaEntity.getId(),
                        shipJpaEntity.getType(),
                        shipJpaEntity.getShipStatus(),
                        shipJpaEntity.getNumHits()
                ));
            }
            cellArray[cellJpaEntity.getyCoord()][cellJpaEntity.getxCoord()] = cell;
        });
        return new Board(boardJpa.getId(), boardJpa.getBoardLength(), shipList, cellArray);

    }

    private void loadCellsOfShip(Ship ship) {
        List<CellJpaEntity> cellJpaEntityList = cellRepository.findByShip_Id(ship.getId());
        int requiredSize = ship.getType().length;

        if (cellJpaEntityList.size() != requiredSize) {
            throw new IllegalStateException("Begin size " + cellJpaEntityList.size() +
                    " is not equal to fixed size " + requiredSize);
        }


        Cell[] cells = new Cell[requiredSize];
        for (int i = 0; i < requiredSize; i++) {
            CellJpaEntity cellJpa = cellJpaEntityList.get(i);
            cells[i] = new Cell(
                    cellJpa.getId(),
                    cellJpa.getHitStatus(),
                    cellJpa.getOccupiedStatus(),
                    cellJpa.getxCoord(),
                    cellJpa.getyCoord()
            );
        }
        ship.setCells(cells);
    }

    @Override
    public Optional<Game> loadGame(UUID id) {
        LOGGER.info("GameDbAdapter is loading game with id {}",id);
        Optional<GameJpaEntity> gameJpaEntityOptional = gameRepository.findById(id);
        if (gameJpaEntityOptional.isPresent()) {
            LOGGER.info("GameDbAdapter found game with id {}",id);
            GameJpaEntity gameJpaEntity = gameJpaEntityOptional.get();
            Map<UUID, Board> boardMap = new HashMap<>();
            UUID player1Id = gameJpaEntity.getPlayer1Id();
            UUID player2Id = gameJpaEntity.getPlayer2Id();
            Optional<BoardJpaEntity> boardJpa1Optional = boardRepository.findBoardJpaEntityByPlayerIdAndGame_Id(player1Id, gameJpaEntity.getId());
            Optional<BoardJpaEntity> boardJpa2Optional = boardRepository.findBoardJpaEntityByPlayerIdAndGame_Id(player2Id, gameJpaEntity.getId());
            if (boardJpa1Optional.isPresent() && boardJpa2Optional.isPresent()) {
                Board board1 = mapBoardJpaToBoard(boardJpa1Optional.get());
                board1.getShips().forEach(this::loadCellsOfShip);
                Board board2 = mapBoardJpaToBoard(boardJpa2Optional.get());
                board2.getShips().forEach(this::loadCellsOfShip);
                boardMap.put(player1Id, board1);
                boardMap.put(player2Id, board2);
                return Optional.of(
                        new Game(
                                gameJpaEntity.getId(),
                                gameJpaEntity.getPlayer1Id(),
                                gameJpaEntity.getPlayer2Id(),
                                boardMap,
                                gameJpaEntity.getCurrentPlayerId(),
                                gameJpaEntity.getStartDateTime()
                        )
                );

            }
        }
        LOGGER.info("GameDbAdapter could not find game with id {}, returning empty optional",id);
        return Optional.empty();
    }

    @Override
    public void updateGame(Game game) {
        saveGame(game);
    }

    private ShipJpaEntity mapShipToShipJpa(Ship ship, BoardJpaEntity boardJpa) {
        System.out.println(ship);

        return new ShipJpaEntity(
                ship.getId(),
                boardJpa,
                ship.getType(),
                ship.getStatus(),
                ship.getNumHits()
        );
    }

    private void saveCellsOfBoard(Cell[][] cells, BoardJpaEntity board) {
        System.out.println(Arrays.deepToString(cells));
        for (int y = 0; y < cells.length; y++) {
            for (int x = 0; x < cells[y].length; x++) {
                Cell cell = cells[y][x];
                ShipJpaEntity shipJpaEntity = (cell.getShip() != null) ? mapShipToShipJpa(cell.getShip(), board) : null;
                if (shipJpaEntity != null) {
                    shipRepository.save(shipJpaEntity);
                }
                CellJpaEntity cellJpa = new CellJpaEntity(
                        cell.getId(),
                        board,
                        x,
                        y,
                        shipJpaEntity,
                        cell.getHitStatus(),
                        cell.getOccupiedStatus()
                );
                cellRepository.save(cellJpa);
            }
        }
    }

    private void saveGame(Game game) {
        GameJpaEntity gameJpaEntity = new GameJpaEntity(
                game.getId(),
                game.getPlayer1Id(),
                game.getPlayer2Id(),
                game.getCurrentPlayerId(),
                game.getStartDateTime()
        );
        GameJpaEntity gameJpa = gameRepository.save(gameJpaEntity);

        UUID player1Id = game.getPlayer1Id();
        Board board1 = game.getBoards().get(player1Id);
        BoardJpaEntity boardJpa1 = mapBoardToBoardJpa(gameJpa, player1Id, board1);
        boardJpa1 = boardRepository.save(boardJpa1);

        Board board2 = game.getBoards().get(game.getPlayer2Id());
        UUID player2Id = game.getPlayer2Id();

        BoardJpaEntity boardJpa2 = mapBoardToBoardJpa(gameJpa, player2Id, board2);
        boardJpa2 = boardRepository.save(boardJpa2);

        saveCellsOfBoard(board1.getCells(), boardJpa1);
        saveCellsOfBoard(board2.getCells(), boardJpa2);
    }

    @Override
    public Game gameCreated(Game game) {
        LOGGER.info("GameDbAdapter is running gameCreated with game {}", game);
        saveGame(game);
        return game;
    }
}
