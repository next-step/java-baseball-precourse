package baseball.domain.exceptions;

public class InvalidRestartOptionException extends BaseballException {
	private static final String MESSAGE = "재시작은 1, 종료는 2를 입력해주세요.";

	public InvalidRestartOptionException() {
		super(MESSAGE);
	}
}
