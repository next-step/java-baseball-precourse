package baseball.domain.exceptions;

public class BaseballException extends IllegalArgumentException {
	private static final String ERROR_PREFIX = "[ERROR] ";

	public BaseballException(String message) {
		super(ERROR_PREFIX + message);
	}
}
