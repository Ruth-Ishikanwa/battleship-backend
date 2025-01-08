package be.kdg.battleship.core;

import be.kdg.battleship.domain.Match;
import be.kdg.battleship.domain.PlayerAchievement;
import be.kdg.battleship.domain.Turn;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static be.kdg.battleship.core.TestValues.MATCH_ID;
import static be.kdg.battleship.core.TestValues.PLAYER1_ID;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ThreeConsecutiveHitsPlayerAchievementAssessorStubbingTest {
    private  ThreeConsecutiveHitsPlayerAchievementAssessorImpl sut;
    private TurnLoadPortStub turnLoadPort;
    @BeforeEach
    void setup(){
        turnLoadPort = new TurnLoadPortStub();
        sut = new ThreeConsecutiveHitsPlayerAchievementAssessorImpl(turnLoadPort);
    }

    @Test
    void threeConsecutiveTurnsWithPointsGreaterThan0ShouldCreateAchievement(){

        // ARRANGE
        ArrayList<Turn> turnList = new ArrayList<>();
        Match match = new Match(MATCH_ID, TestValues.PLAYER1_ID, TestValues.PLAYER2_ID);
        for (int i = 0; i< 3; i++){
            Turn turn = new Turn(UUID.randomUUID(), PLAYER1_ID, 1, 1, LocalDateTime.now(), match);
            turn.incrementPointsEarned();
            turnList.add(turn);
        }
        turnLoadPort.setTurns(turnList);

        // ACT
        Optional<PlayerAchievement> playerAchievementOptional = sut.playerAchievement(MATCH_ID, PLAYER1_ID);

        // ASSERT
        assertTrue(playerAchievementOptional.isPresent());
        PlayerAchievement playerAchievement = playerAchievementOptional.get();
        assertEquals(PLAYER1_ID, playerAchievement.getPlayerId());
        assertEquals("Expert marksman", playerAchievement.getName() );


    }



}