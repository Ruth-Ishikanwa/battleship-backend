package be.kdg.battleship.adapters.in.web.dtos;

import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;
import java.util.UUID;

public class GameDto {
    private UUID id;
    private UUID player1Id;
    private UUID player2Id;
    private UUID currentPlayerId;
    private BoardDto opponentBoard;
    private PlayerBoardDto playerBoard;
    private boolean isOver;
    private LocalDateTime startDateTime;

    public GameDto(UUID id, UUID player1Id, UUID player2Id, UUID currentPlayerId, BoardDto opponentBoard, PlayerBoardDto playerBoard, boolean isOver, LocalDateTime startDateTime) {
        this.id = id;
        this.player1Id = player1Id;
        this.player2Id = player2Id;
        this.currentPlayerId = currentPlayerId;
        this.opponentBoard = opponentBoard;
        this.playerBoard = playerBoard;
        this.isOver = isOver;
        this.startDateTime = startDateTime;
    }

    public GameDto() {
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

    public UUID getCurrentPlayerId() {
        return currentPlayerId;
    }

    public void setCurrentPlayerId(UUID currentPlayerId) {
        this.currentPlayerId = currentPlayerId;
    }

    public BoardDto getOpponentBoard() {
        return opponentBoard;
    }

    public void setOpponentBoard(BoardDto opponentBoard) {
        this.opponentBoard = opponentBoard;
    }

    public PlayerBoardDto getPlayerBoard() {
        return playerBoard;
    }

    public void setPlayerBoard(PlayerBoardDto playerBoard) {
        this.playerBoard = playerBoard;
    }

    public boolean isOver() {
        return isOver;
    }

    public void setOver(boolean over) {
        isOver = over;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDateTime getStartDateTime() {
        return startDateTime;
    }

    public void setStartDateTime(LocalDateTime startDateTime) {
        this.startDateTime = startDateTime;
    }
}
