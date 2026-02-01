package view;

import model.game.Result;

public class OutputView {
	private static final String ERROR_PREFIX = "[ERROR]";
	private static final String GAME_CLEAR_MESSAGE = "3개의 숫자를 모두 맞히셨습니다! 게임 끝";

	public void printResult(Result result) {
		System.out.println(result);
	}

	public void printGameClearMessage() {
		System.out.println(GAME_CLEAR_MESSAGE);
	}

	public void printErrorMessage(String message) {
		if (message != null && message.startsWith(ERROR_PREFIX)) {
			System.out.println(message);
			return;
		}
		System.out.println(ERROR_PREFIX + " " + (message == null ? "잘못된 입력입니다." : message));
	}
}
