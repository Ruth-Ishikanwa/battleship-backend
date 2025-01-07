package be.kdg.battleship.adapters.out.ampq;

import be.kdg.battleship.adapters.out.ampq.events.TurnTakenEvent;
import be.kdg.battleship.domain.Turn;
import be.kdg.battleship.ports.out.TurnTakenPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;


@Component
@Profile("!test")
public class TurnTakenAmqpPublisher implements TurnTakenPort {

    private static final Logger LOGGER = LoggerFactory.getLogger(TurnTakenAmqpPublisher.class);

    private static final String EXCHANGE_NAME = "games_topic_exchange";
    private final RabbitTemplate rabbitTemplate;

    public TurnTakenAmqpPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public void turnTaken(Turn turn) {
        final String routingKey = "match.turns";
        TurnTakenEvent turnEvent = new TurnTakenEvent(turn.getMatch().getId(), turn.getPlayerId(), LocalDateTime.now(), turn.getPointsEarned());
        LOGGER.info("Publishing turn event {}", turnEvent);
        rabbitTemplate.convertAndSend(EXCHANGE_NAME, routingKey, turnEvent);
    }
}
