package baseball.view;

import baseball.model.CompareResult;

public class OutputView {

	private static final String GAME_END_MESSAGE = "숫자를 모두 맞히셨습니다! 게임 끝";
	private static final String ERROR_PREFIX = "[ERROR] ";

	public void printResult(CompareResult result) {
		if (result.strike() == 0 && result.ball() == 0) {
			System.out.println("낫싱");
			return;
		}
		if (result.strike() > 0 && result.ball() > 0) {
			System.out.println(result.strike() + "스트라이크 " + result.ball() + "볼");
			return;
		}
		if (result.strike() > 0) {
			System.out.println(result.strike() + "스트라이크");
			return;
		}
		System.out.println(result.ball() + "볼");
	}

	public void printGameEnd(int length) {
		System.out.println(length + "개의 " + GAME_END_MESSAGE);
	}

	public void printError(String message) {
		System.out.println(ERROR_PREFIX + message);
	}
}
