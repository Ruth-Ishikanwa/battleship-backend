package be.kdg.battleship.adapters.out.db;

import be.kdg.battleship.adapters.out.db.entities.BoardJpaEntity;
import be.kdg.battleship.adapters.out.db.entities.CellJpaEntity;
import be.kdg.battleship.adapters.out.db.entities.GameJpaEntity;
import be.kdg.battleship.adapters.out.db.entities.ShipJpaEntity;
import be.kdg.battleship.domain.Board;
import be.kdg.battleship.domain.Cell;
import be.kdg.battleship.domain.Match;
import be.kdg.battleship.domain.Ship;
import be.kdg.battleship.ports.out.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
@Profile("!test")
public class MatchDbAdapter implements MatchCreatedPort, MatchLoadPort, MatchUpdatePort, ShipUpdatePort, ShipLoadPort, CellLoadPort {
    private static final Logger LOGGER = LoggerFactory.getLogger(MatchDbAdapter.class);

    private final SpringDataGameRepository gameRepository;
    private final SpringDataCellRepository cellRepository;
    private final SpringDataShipRepository shipRepository;
    private final SpringDataBoardRepository boardRepository;


    public MatchDbAdapter(SpringDataGameRepository gameRepository, SpringDataCellRepository cellRepository, SpringDataShipRepository shipRepository, SpringDataBoardRepository boardRepository) {
        this.gameRepository = gameRepository;
        this.cellRepository = cellRepository;
        this.shipRepository = shipRepository;
        this.boardRepository = boardRepository;
    }

    @Override
    public List<Cell> loadCellsByShipId(UUID shipId) {

        return cellRepository.findByShipId(shipId).stream().map(cellJpa -> new Cell(
                cellJpa.getId(),
                cellJpa.getxCoord(),
                cellJpa.getyCoord(),
                cellJpa.getHitStatus(),
                cellJpa.getOccupiedStatus(),
                cellJpa.getShipId()
        )).toList();
    }

    @Override
    public void updateShip(Ship ship) {
        Optional<ShipJpaEntity> shipJpaEntityOptional = shipRepository.findById(ship.getId());
        if (shipJpaEntityOptional.isPresent()) {
            ShipJpaEntity shipJpaEntity = shipJpaEntityOptional.get();
            shipJpaEntity.setShipStatus(ship.getStatus());
            shipJpaEntity.setNumHits(ship.getNumHits());
            shipRepository.save(shipJpaEntity);
        }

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
                    cellJpaEntity.getxCoord(),
                    cellJpaEntity.getyCoord(),
                    cellJpaEntity.getHitStatus(),
                    cellJpaEntity.getOccupiedStatus(),
                    cellJpaEntity.getShipId()
            );

            cellArray[cellJpaEntity.getyCoord()][cellJpaEntity.getxCoord()] = cell;
        });
        return new Board(boardJpa.getId(), boardJpa.getBoardLength(), shipList, cellArray);

    }


    private Match mapGameJpaEntityToGame(GameJpaEntity gameJpaEntity) {
        Map<UUID, Board> boardMap = new HashMap<>();
        UUID player1Id = gameJpaEntity.getPlayer1Id();
        UUID player2Id = gameJpaEntity.getPlayer2Id();
        Optional<BoardJpaEntity> boardJpa1Optional = boardRepository.findBoardJpaEntityByPlayerIdAndGame_Id(player1Id, gameJpaEntity.getId());
        Optional<BoardJpaEntity> boardJpa2Optional = boardRepository.findBoardJpaEntityByPlayerIdAndGame_Id(player2Id, gameJpaEntity.getId());
        if (boardJpa1Optional.isPresent() && boardJpa2Optional.isPresent()) {
            Board board1 = mapBoardJpaToBoard(boardJpa1Optional.get());
//            board1.getShips().forEach(this::loadCellsOfShip);
            Board board2 = mapBoardJpaToBoard(boardJpa2Optional.get());
//            board2.getShips().forEach(this::loadCellsOfShip);
            boardMap.put(player1Id, board1);
            boardMap.put(player2Id, board2);
            return new Match(
                    gameJpaEntity.getId(),
                    gameJpaEntity.getPlayer1Id(),
                    gameJpaEntity.getPlayer2Id(),
                    boardMap,
                    gameJpaEntity.getCurrentPlayerId(),
                    gameJpaEntity.getStartDateTime()
            );
        }
        return null;
    }

    @Override
    public Optional<Match> loadGame(UUID id) {
        LOGGER.info("MatchDbAdapter is loading game with id {}", id);
        Optional<GameJpaEntity> gameJpaEntityOptional = gameRepository.findById(id);
        if (gameJpaEntityOptional.isPresent()) {
            LOGGER.info("MatchDbAdapter found match with id {}", id);
            GameJpaEntity gameJpaEntity = gameJpaEntityOptional.get();
            Match match = mapGameJpaEntityToGame(gameJpaEntity);
            if (match != null) {
                return Optional.of(match);
            }
        }
        LOGGER.info("MatchDbAdapter could not find game with id {}, returning empty optional", id);
        return Optional.empty();
    }

    @Override
    public Match matchUpdated(Match match) {
        saveGame(match);
        return loadGame(match.getId()).get();
    }


    private void saveCellsOfBoard(Cell[][] cells, BoardJpaEntity board) {
        System.out.println(Arrays.deepToString(cells));
        for (int y = 0; y < cells.length; y++) {
            for (int x = 0; x < cells[y].length; x++) {
                Cell cell = cells[y][x];

                CellJpaEntity cellJpa = new CellJpaEntity(
                        cell.getId(),
                        board,
                        x,
                        y,
                        cell.getShipId(),
                        cell.getHitStatus(),
                        cell.getOccupiedStatus()
                );
                cellRepository.save(cellJpa);
            }
        }
    }


    private void saveGame(Match match) {
        GameJpaEntity gameJpaEntity = new GameJpaEntity(
                match.getId(),
                match.getPlayer1Id(),
                match.getPlayer2Id(),
                match.getCurrentPlayerId(),
                match.getStartDateTime()
        );
        GameJpaEntity gameJpa = gameRepository.save(gameJpaEntity);


        UUID player1Id = match.getPlayer1Id();
        Board board1 = match.getBoards().get(player1Id);
        BoardJpaEntity boardJpa1 = mapBoardToBoardJpa(gameJpa, player1Id, board1);
        boardJpa1 = boardRepository.save(boardJpa1);


        Board board2 = match.getBoards().get(match.getPlayer2Id());
        UUID player2Id = match.getPlayer2Id();


        BoardJpaEntity boardJpa2 = mapBoardToBoardJpa(gameJpa, player2Id, board2);
        boardJpa2 = boardRepository.save(boardJpa2);

        saveCellsOfBoard(board1.getCells(), boardJpa1);
        saveCellsOfBoard(board2.getCells(), boardJpa2);
    }

    @Override
    public Match matchCreated(Match match) {
        LOGGER.info("MatchDbAdapter is running gameCreated with match {}", match);
        saveGame(match);
        Board board1 = match.getBoards().get(match.getPlayer1Id());
        Board board2 = match.getBoards().get(match.getPlayer2Id());
        Optional<BoardJpaEntity> board1Jpa = boardRepository.findById(board1.getId());
        Optional<BoardJpaEntity> board2Jpa = boardRepository.findById(board2.getId());
        saveShips(board1.getShips(), board1Jpa.get() );
        saveShips(board2.getShips(), board2Jpa.get());
        return match;
    }

    private void saveShips(List<Ship> ships, BoardJpaEntity board){
        ships.forEach(ship -> shipRepository.save(
                new ShipJpaEntity(
                        ship.getId(),
                        board,
                        ship.getType(),
                        ship.getStatus(),
                        ship.getNumHits()
                )));
    }

    @Override
    public List<Match> loadAvailableGames(UUID userId) {
        LOGGER.info("MatchDbAdapter is running loadAvailableGames");
        List<GameJpaEntity> gameJpaEntities = gameRepository.findAllByPlayer1IdEqualsOrPlayer2IdEquals(userId, userId);
        return gameJpaEntities.stream().map(this::mapGameJpaEntityToGame).toList();
    }

    @Override
    public Optional<Ship> loadShipById(UUID id) {
        Optional<ShipJpaEntity> shipJpaEntityOptional = shipRepository.findById(id);
        if (shipJpaEntityOptional.isPresent()){
            ShipJpaEntity shipJpaEntity = shipJpaEntityOptional.get();
            return Optional.of(
                    new Ship(shipJpaEntity.getId(), shipJpaEntity.getType(), shipJpaEntity.getShipStatus(), shipJpaEntity.getNumHits())
            );
        }
        return Optional.empty();
    }
}
