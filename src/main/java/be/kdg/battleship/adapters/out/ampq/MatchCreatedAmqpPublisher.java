package be.kdg.battleship.adapters.out.ampq;

import be.kdg.battleship.adapters.out.ampq.events.MatchCreatedEvent;
import be.kdg.battleship.adapters.out.ampq.events.TurnTakenEvent;
import be.kdg.battleship.domain.Match;
import be.kdg.battleship.ports.out.MatchCreatedPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;


@Component
public class MatchCreatedAmqpPublisher implements MatchCreatedPort {

    private static final Logger LOGGER = LoggerFactory.getLogger(MatchCreatedAmqpPublisher.class);

    private static final String EXCHANGE_NAME = "games_topic_exchange";
    private final RabbitTemplate rabbitTemplate;

    public MatchCreatedAmqpPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public Match matchCreated(Match match) {
        LOGGER.info("MatchCreatedAmqpPublisher is running matchCreated");
        MatchCreatedEvent event = new MatchCreatedEvent(
                match.getPlayer1Id(),
                match.getPlayer2Id(),
                match.getId(),
                match.getStartDateTime(),
                "Battleship");
        final String routingKey = "match.created";
        LOGGER.info("Publishing match create event {}", event);
        rabbitTemplate.convertAndSend(EXCHANGE_NAME, routingKey, event);
        return match;
    }
}
