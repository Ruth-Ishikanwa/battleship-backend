package be.kdg.battleship.adapters.out.ampq;

import be.kdg.battleship.adapters.out.ampq.events.PlayerGameAchievementEvent;
import be.kdg.battleship.adapters.out.ampq.events.TurnTakenEvent;
import be.kdg.battleship.domain.PlayerAchievement;
import be.kdg.battleship.ports.out.PlayerAchievementCreatedPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;


@Component
public class PlayerAchievementCreatedPublisher implements PlayerAchievementCreatedPort {
    private static final Logger LOGGER = LoggerFactory.getLogger(PlayerAchievementCreatedPublisher.class);

    private static final String EXCHANGE_NAME = "games_topic_exchange";
    private final RabbitTemplate rabbitTemplate;

    public PlayerAchievementCreatedPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public void playerAchievementCreated(PlayerAchievement playerAchievement) {
        LOGGER.info("PlayerAchievementCreatedPublisher is running playerAchievementCreated");
        final String routingKey = "player.achievements";
        PlayerGameAchievementEvent event = new PlayerGameAchievementEvent(
                playerAchievement.getPlayerId(),
                "Battleship",
                playerAchievement.getName(),
                playerAchievement.getDescription()
        );
        LOGGER.info("Publishing achievement event {}", event);
        rabbitTemplate.convertAndSend(EXCHANGE_NAME, routingKey, event);

    }
}
