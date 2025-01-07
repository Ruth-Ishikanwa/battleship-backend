package be.kdg.battleship.domain;

import java.time.LocalDateTime;
import java.util.*;

public class Match {

    private UUID id;
    private UUID player1Id;
    private UUID player2Id;
    private Map<UUID, Board> boards = new HashMap<>();
    private UUID currentPlayerId;
    private LocalDateTime startDateTime;


    public Match(UUID id, UUID player1Id, UUID player2Id) {
        this.id = id;
        this.player1Id = player1Id;
        this.currentPlayerId = player1Id;
        this.player2Id = player2Id;
        this.startDateTime = LocalDateTime.now();
        createBoards();
    }

    public Match(UUID id, UUID player1Id, UUID player2Id, Map<UUID, Board> boards, UUID currentPlayerId, LocalDateTime startDateTime) {
        this.id = id;
        this.player1Id = player1Id;
        this.player2Id = player2Id;
        this.boards = boards;
        this.currentPlayerId = currentPlayerId;
        this.startDateTime = startDateTime;
    }

    public Board getOpponentBoard(UUID playerId){
        UUID opponentId = player1Id.equals(playerId) ? player2Id : player1Id;
        return boards.get(opponentId);
    }

    public boolean hasPlayer(UUID playerId) {
        return playerId.equals(playerId) || player2Id.equals(playerId);
    }
    public void createBoards(){
        Board player1Board = new Board( 10);
        boards.put(player1Id, player1Board);
        Board player2Board = new Board( 10);
        boards.put(player2Id, player2Board);
    }

    private void switchCurrentPlayer(){
        this.currentPlayerId = (this.currentPlayerId.equals(player1Id) ? player2Id : player1Id);
    }

    public boolean playerCanTakeTurn(UUID playerId){
        return this.currentPlayerId.equals(playerId);
    }

    public Turn takeTurn( int attackX, int attackY){
        UUID opponent = currentPlayerId.equals(player1Id) ? player2Id : player1Id;
        Board board = boards.get(opponent);
        Turn turn = new Turn(currentPlayerId, attackX, attackY, this);
        turn = board.takeTurn(turn);
        Turn finalTurn = turn;
        Optional<Ship> shipOptional = board.getShips().stream().filter(s -> s.getId().equals(finalTurn.getAttackedShipId())).findAny();
        shipOptional.ifPresent(Ship::hit);
        switchCurrentPlayer();
        return turn;
    }

    public boolean isOver(){
        for (Board board : boards.values()) {
            if (board != null && board.allShipsSunk()) {
                return true;
            }
        }
        return false;
    }


    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getPlayer1Id() {
        return player1Id;
    }

    public void setPlayer1Id(UUID player1Id) {
        this.player1Id = player1Id;
    }

    public UUID getPlayer2Id() {
        return player2Id;
    }

    public void setPlayer2Id(UUID player2Id) {
        this.player2Id = player2Id;
    }

    public Map<UUID, Board> getBoards() {
        return boards;
    }

    public void setBoards(Map<UUID, Board> boards) {
        this.boards = boards;
    }

    public UUID getCurrentPlayerId() {
        return currentPlayerId;
    }

    public void setCurrentPlayerId(UUID currentPlayerId) {
        this.currentPlayerId = currentPlayerId;
    }

    public LocalDateTime getStartDateTime() {
        return startDateTime;
    }

    public void setStartDateTime(LocalDateTime startDateTime) {
        this.startDateTime = startDateTime;
    }


    public Board getBoardByPlayerId(UUID playerId){
        return boards.get(playerId);
    }
    @Override
    public String toString() {
        return "Match{" +
                "id=" + id +
                ", player1Id=" + player1Id +
                ", player2Id=" + player2Id +
                ", currentPlayerId=" + currentPlayerId +
                ", startDateTime=" + startDateTime +
                '}';
    }


}
