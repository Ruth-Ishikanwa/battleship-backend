package be.kdg.battleship.core;

import be.kdg.battleship.domain.Match;
import be.kdg.battleship.ports.out.MatchLoadPort;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class MatchLoadPortStub implements MatchLoadPort {

    private Match match;
    @Override
    public Optional<Match> loadGame(UUID id) {
        if (match != null && match.getId().equals(id)){
            return Optional.of(match);
        }
        return Optional.empty();
    }

    @Override
    public List<Match> loadAvailableGames(UUID userId) {
        return List.of();
    }

    public Match getMatch() {
        return match;
    }

    public void setMatch(Match match) {
        System.out.println("Setting new match, matchId");
        System.out.println(match.getId());
        this.match = match;
    }
}
