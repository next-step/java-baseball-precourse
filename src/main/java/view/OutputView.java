package view;

import model.Result;

public class OutputView {
	private static final String GAME_CLEAR_MESSAGE = "3개의 숫자를 모두 맞히셨습니다! 게임 끝";

	public void printResult(Result result) {
		System.out.println(result);
	}

	public void printGameClearMessage() {
		System.out.println(GAME_CLEAR_MESSAGE);
	}
}
