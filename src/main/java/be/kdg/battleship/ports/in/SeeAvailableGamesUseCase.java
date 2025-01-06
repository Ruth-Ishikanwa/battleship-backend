package be.kdg.battleship.ports.in;

import be.kdg.battleship.domain.Match;

import java.util.List;

public interface SeeAvailableGamesUseCase {


    List<Match> getAvailableGames(SeeAvailableGamesCommand command);
}
