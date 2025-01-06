package be.kdg.battleship.adapters.in.web;

import be.kdg.battleship.adapters.in.web.dtos.BoardDto;
import be.kdg.battleship.adapters.in.web.dtos.GameDto;

import be.kdg.battleship.adapters.in.web.dtos.TurnDto;
import be.kdg.battleship.domain.Match;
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
public class MatchController {
    private static final Logger LOGGER = LoggerFactory.getLogger(MatchController.class);
    private final TakeTurnUseCase takeTurnUseCase;
    private final SeeMatchStatusUseCase seeMatchStatusUseCase;
    private final SeeAvailableGamesUseCase seeAvailableGamesUseCase;

    public MatchController(TakeTurnUseCase takeTurnUseCase, SeeMatchStatusUseCase seeMatchStatusUseCase, SeeAvailableGamesUseCase seeAvailableGamesUseCase) {
        this.takeTurnUseCase = takeTurnUseCase;
        this.seeMatchStatusUseCase = seeMatchStatusUseCase;
        this.seeAvailableGamesUseCase = seeAvailableGamesUseCase;
    }

    @GetMapping()
    @PreAuthorize("hasAuthority('player')")
    public ResponseEntity<List<GameDto>> getOpenGames(
            @AuthenticationPrincipal Jwt token) {
        LOGGER.info("MatchController is running getOpenGames");
        UUID userId = UUID.fromString((String) token.getClaims().get("sub"));
        List<Match> matchList = seeAvailableGamesUseCase.getAvailableGames(new SeeAvailableGamesCommand(userId));

        return new ResponseEntity<>(matchList.stream().map(game -> {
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
        Match match = seeMatchStatusUseCase.seeMatchStatus(new SeeMatchStatusCommand(gameId, userId));
        UUID opponentId = userId.equals(match.getPlayer1Id()) ? match.getPlayer2Id() : match.getPlayer1Id();
        return new ResponseEntity<>(
                new GameDto(
                        match.getId(),
                        match.getPlayer1Id(),
                        match.getPlayer2Id(),
                        match.getCurrentPlayerId(),
                        BoardMapper.boardToOpponentBoardDto(match.getBoards().get(opponentId)),
                        BoardMapper.boardToPlayerBoard(match.getBoards().get(userId)),
                        match.isOver(),
                        match.getStartDateTime()
                ),
                HttpStatus.OK);
    }


    @PatchMapping("/{gameId}/opponent-board")
    @PreAuthorize("hasAuthority('player')")
    public ResponseEntity<BoardDto> playTurn(@PathVariable UUID gameId,
                                             @AuthenticationPrincipal Jwt token,
                                             @RequestBody TurnDto turn) {
        LOGGER.info("Claims of token {}", token.getClaims());
        LOGGER.info("MatchController is running playTurn with turn {}", turn);
        UUID userId = UUID.fromString((String) token.getClaims().get("sub"));
        Match match = takeTurnUseCase.takeTurn(new TakeTurnCommand(userId, gameId, turn.getAttackX(), turn.getAttackY()));
        UUID opponentId = userId.equals(match.getPlayer1Id()) ? match.getPlayer2Id() : match.getPlayer1Id();
        return new ResponseEntity<>(
                BoardMapper.boardToOpponentBoardDto(match.getBoards().get(opponentId)),
                HttpStatus.OK);
    }

}
