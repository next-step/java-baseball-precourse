package baseball.domain.exceptions;

public class InvalidPlayerNumbersException extends IllegalArgumentException {
	private static final String ERROR_PREFIX = "[ERROR] ";

	public InvalidPlayerNumbersException(String message) {
		super(ERROR_PREFIX + message);
	}
}
