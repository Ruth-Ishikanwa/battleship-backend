package be.kdg.battleship.adapters.in.amqp;

import be.kdg.battleship.ports.in.CreateMatchUseCase;
import be.kdg.battleship.ports.in.StartGameCommand;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class CreateNewMatchListener {

    private final CreateMatchUseCase createMatchUseCase;
    private static final String BATTLESHIP_QUEUE = "battleship_queue";

    private static final Logger LOGGER = LoggerFactory.getLogger(CreateNewMatchListener.class);

    public CreateNewMatchListener(CreateMatchUseCase createMatchUseCase) {
        this.createMatchUseCase = createMatchUseCase;
    }

    @RabbitListener(queues = BATTLESHIP_QUEUE)
    public void createNewGame(StartGameCommand command){
        LOGGER.info("CreateNewMatchListener is running createNewGame with command {} ", command);
        createMatchUseCase.createGame(command);
    }
}
