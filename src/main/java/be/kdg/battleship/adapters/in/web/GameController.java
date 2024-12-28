package be.kdg.battleship.adapters.in.web;

import be.kdg.battleship.adapters.in.web.dtos.BoardDto;
import be.kdg.battleship.adapters.in.web.dtos.GameDto;

import be.kdg.battleship.adapters.in.web.dtos.TurnDto;
import be.kdg.battleship.domain.Game;
import be.kdg.battleship.ports.in.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/games")
public class GameController {
    private static final Logger LOGGER = LoggerFactory.getLogger(GameController.class);
    private final TakeTurnUseCase takeTurnUseCase;
    private final SeeGameStatusUseCase seeGameStatusUseCase;
    private final SeeAvailableGamesUseCase seeAvailableGamesUseCase;

    public GameController(TakeTurnUseCase takeTurnUseCase, SeeGameStatusUseCase seeGameStatusUseCase, SeeAvailableGamesUseCase seeAvailableGamesUseCase) {
        this.takeTurnUseCase = takeTurnUseCase;
        this.seeGameStatusUseCase = seeGameStatusUseCase;
        this.seeAvailableGamesUseCase = seeAvailableGamesUseCase;
    }

    @GetMapping()
    @PreAuthorize("hasAuthority('player')")
    public ResponseEntity<List<GameDto>> getOpenGames(
            @AuthenticationPrincipal Jwt token) {
        LOGGER.info("GameController is running getOpenGames");
        UUID userId = UUID.fromString((String) token.getClaims().get("sub"));
        List<Game> gameList = seeAvailableGamesUseCase.getAvailableGames(new SeeAvailableGamesCommand(userId));
        return new ResponseEntity<>(gameList.stream().map(game -> {
                    UUID opponentId = game.getPlayer1Id().equals(userId) ? game.getPlayer2Id() : game.getPlayer1Id();
                    return new GameDto(
                            game.getId(),
                            game.getPlayer1Id(),
                            game.getPlayer2Id(),
                            game.getCurrentPlayerId(),
                            BoardMapper.boardToOpponentBoardDto(game.getBoards().get(opponentId)),
                            BoardMapper.boardToPlayerBoard(game.getBoards().get(userId)),
                            game.isOver(),
                            game.getStartDateTime()
                    );
                }
        ).toList(),
                HttpStatus.OK);


    }


    @GetMapping("/{gameId}")
    @PreAuthorize("hasAuthority('player')")
    public ResponseEntity<GameDto> getGameStatus(@PathVariable UUID gameId,
                                                 @AuthenticationPrincipal Jwt token) {
        UUID userId = UUID.fromString((String) token.getClaims().get("sub"));
        Game game = seeGameStatusUseCase.seeGameStatus(new SeeGameStatusCommand(gameId, userId));
        UUID opponentId = userId.equals(game.getPlayer1Id()) ? game.getPlayer2Id() : game.getPlayer1Id();
        return new ResponseEntity<>(
                new GameDto(
                        game.getId(),
                        game.getPlayer1Id(),
                        game.getPlayer2Id(),
                        game.getCurrentPlayerId(),
                        BoardMapper.boardToOpponentBoardDto(game.getBoards().get(opponentId)),
                        BoardMapper.boardToPlayerBoard(game.getBoards().get(userId)),
                        game.isOver(),
                        game.getStartDateTime()
                ),
                HttpStatus.OK);
    }


    @PatchMapping("/{gameId}/opponent-board")
    @PreAuthorize("hasAuthority('player')")
    public ResponseEntity<BoardDto> playTurn(@PathVariable UUID gameId,
                                             @AuthenticationPrincipal Jwt token,
                                             @RequestBody TurnDto turn) {
        LOGGER.info("Claims of token {}", token.getClaims());
        LOGGER.info("GameController is running playTurn with turn {}", turn);
        UUID userId = UUID.fromString((String) token.getClaims().get("sub"));
        Game game = takeTurnUseCase.takeTurn(new TakeTurnCommand(userId, gameId, turn.getAttackX(), turn.getAttackY()));
        UUID opponentId = userId.equals(game.getPlayer1Id()) ? game.getPlayer2Id() : game.getPlayer1Id();
        return new ResponseEntity<>(
                BoardMapper.boardToOpponentBoardDto(game.getBoards().get(opponentId)),
                HttpStatus.OK);
    }

}
