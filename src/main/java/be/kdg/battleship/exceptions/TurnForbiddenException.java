package be.kdg.battleship.exceptions;



import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value= HttpStatus.FORBIDDEN)
public class TurnForbiddenException extends RuntimeException{
  public TurnForbiddenException(String message) {
    super(message);
  }
}
