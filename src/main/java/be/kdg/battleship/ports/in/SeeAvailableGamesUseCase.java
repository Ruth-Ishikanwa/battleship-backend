package be.kdg.battleship.ports.in;

import be.kdg.battleship.domain.Game;

import java.util.List;
import java.util.UUID;

public interface SeeAvailableGamesUseCase {


    List<Game> getAvailableGames(SeeAvailableGamesCommand command);
}
