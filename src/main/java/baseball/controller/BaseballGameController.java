package baseball.controller;

import baseball.domain.BaseballNumber;
import baseball.domain.BaseballResult;
import baseball.view.InputView;
import baseball.view.OutputView;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class BaseballGameController {
	private final InputView inputView;
	private final OutputView outputView;

	public static BaseballGameController create() {
		return new BaseballGameController(new InputView(), new OutputView());
	}

	public void play() {
		while (true) {
			BaseballNumber answer = BaseballNumber.random();
			playGame(answer);
			if (shouldEnd()) {
				return;
			}
		}
	}

	private void playGame(BaseballNumber answer) {
		while (true) {
			BaseballNumber guess = readValidGuess();
			BaseballResult result = BaseballResult.of(answer, guess);
			printResult(result);
			if (result.isGameEnd()) {
				outputView.printGameEnd();
				return;
			}
		}
	}

	private BaseballNumber readValidGuess() {
		while (true) {
			try {
				String input = inputView.readGuess();
				return BaseballNumber.from(input);
			} catch (IllegalArgumentException e) {
				outputView.printError(e.getMessage());
			}
		}
	}

	private boolean shouldEnd() {
		while (true) {
			try {
				String input = inputView.readRestartCommand();
				return parseRestartCommand(input);
			} catch (IllegalArgumentException e) {
				outputView.printError(e.getMessage());
			}
		}
	}

	private void printResult(BaseballResult result) {
		outputView.printResult(result);
	}

	private boolean parseRestartCommand(String input) {
		if ("1".equals(input)) {
			return false;
		}
		if ("2".equals(input)) {
			return true;
		}
		throw new IllegalArgumentException("1 또는 2만 입력할 수 있습니다.");
	}
}
