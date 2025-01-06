package be.kdg.battleship.adapters.out.ampq;

import be.kdg.battleship.adapters.out.ampq.events.MatchCreatedEvent;
import be.kdg.battleship.adapters.out.ampq.events.MatchEndedEvent;
import be.kdg.battleship.adapters.out.ampq.events.MatchOutcome;
import be.kdg.battleship.adapters.out.ampq.events.PlayerMatchOutcome;
import be.kdg.battleship.domain.Match;
import be.kdg.battleship.ports.out.MatchEndedPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Component
@Profile("!test")
public class MatchEndedAmqpPublisher implements MatchEndedPort {

    private static final Logger LOGGER = LoggerFactory.getLogger(MatchEndedAmqpPublisher.class);

    private static final String EXCHANGE_NAME = "games_topic_exchange";
    private final RabbitTemplate rabbitTemplate;

    public MatchEndedAmqpPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }



    private PlayerMatchOutcome createMatchOutcome(Match match, UUID playerId) {
        boolean hasLost = match.getBoards().get(playerId).allShipsSunk();
        return new PlayerMatchOutcome(playerId, hasLost ? MatchOutcome.LOSS : MatchOutcome.WIN);
    }

    @Override
    public void matchEnded(Match match) {
        LOGGER.info("MatchEndedAmqpPublisher is running matchEnded");
        List<PlayerMatchOutcome> matchOutcomeList = new ArrayList<>();
        matchOutcomeList.add(createMatchOutcome(match, match.getPlayer1Id()));
        matchOutcomeList.add(createMatchOutcome(match, match.getPlayer2Id()));
        MatchEndedEvent event = new MatchEndedEvent(
                match.getId(),
                LocalDateTime.now(),
                matchOutcomeList
                );
        final String routingKey = "match.ended";
        LOGGER.info("Publishing match end event {}", event);
        rabbitTemplate.convertAndSend(EXCHANGE_NAME, routingKey, event);

    }
}
