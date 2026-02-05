package baseball.domain.exceptions;

public class GameNotStartedException extends BaseballException {
	public GameNotStartedException(String message) {
		super(message);
	}
}
