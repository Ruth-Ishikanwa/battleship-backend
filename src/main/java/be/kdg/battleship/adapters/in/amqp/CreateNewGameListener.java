package be.kdg.battleship.adapters.in.amqp;

import be.kdg.battleship.ports.in.CreateGameUseCase;
import be.kdg.battleship.ports.in.StartGameCommand;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class CreateNewGameListener {

    private final CreateGameUseCase createGameUseCase;
    private static final String BATTLESHIP_QUEUE = "battleship_queue";

    private static final Logger LOGGER = LoggerFactory.getLogger(CreateNewGameListener.class);

    public CreateNewGameListener(CreateGameUseCase createGameUseCase) {
        this.createGameUseCase = createGameUseCase;
    }

    @RabbitListener(queues = BATTLESHIP_QUEUE)
    public void createNewGame(StartGameCommand command){
        LOGGER.info("CreateNewGameListener is running createNewGame with command {} ", command);
        createGameUseCase.createGame(command);
    }
}
