package baseball.ui;

import baseball.domain.exceptions.BaseballException;

public class ErrorHandler {
	public void printError(BaseballException exception) {
		System.out.println(exception.getMessage());
	}
}
