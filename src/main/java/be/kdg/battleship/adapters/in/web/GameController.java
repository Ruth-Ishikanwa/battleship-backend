package be.kdg.battleship.adapters.in.web;

import be.kdg.battleship.adapters.in.amqp.CreateNewGameListener;
import be.kdg.battleship.adapters.in.web.dtos.BoardDto;
import be.kdg.battleship.adapters.in.web.dtos.GameDto;

import be.kdg.battleship.adapters.in.web.dtos.PlayerBoardDto;
import be.kdg.battleship.adapters.in.web.dtos.TurnDto;
import be.kdg.battleship.domain.Game;
import be.kdg.battleship.ports.in.SeeGameStatusCommand;
import be.kdg.battleship.ports.in.SeeGameStatusUseCase;
import be.kdg.battleship.ports.in.TakeTurnCommand;
import be.kdg.battleship.ports.in.TakeTurnUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/games")
public class GameController {
    private static final Logger LOGGER = LoggerFactory.getLogger(GameController.class);
    private final TakeTurnUseCase takeTurnUseCase;
    private final SeeGameStatusUseCase seeGameStatusUseCase;

    public GameController(TakeTurnUseCase takeTurnUseCase, SeeGameStatusUseCase seeGameStatusUseCase) {
        this.takeTurnUseCase = takeTurnUseCase;
        this.seeGameStatusUseCase = seeGameStatusUseCase;
    }

    @GetMapping("/{gameId}")
    @PreAuthorize("hasAuthority('player')")
    public ResponseEntity<GameDto> getGameStatus(@PathVariable UUID gameId,
                                                 @AuthenticationPrincipal Jwt token) {
        UUID userId = UUID.fromString((String) token.getClaims().get("sub"));
        Game game = seeGameStatusUseCase.seeGameStatus(new SeeGameStatusCommand(gameId, userId));
        UUID opponentId = userId.equals(game.getPlayer1Id()) ? game.getPlayer2Id() : game.getPlayer1Id();
        return new ResponseEntity<>(
                new GameDto(game.getPlayer1Id(),
                        game.getPlayer2Id(),
                        game.getCurrentPlayerId(),
                        BoardMapper.boardToOpponentBoardDto(game.getBoards().get(opponentId)),
                        BoardMapper.boardToPlayerBoard(game.getBoards().get(userId)),
                        game.isOver()),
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
