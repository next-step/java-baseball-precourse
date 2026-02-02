package baseball.ui;

import baseball.domain.models.HintResult;

public class OutputView {
	private static final String INPUT_PROMPT = "숫자를 입력해주세요: ";
	private static final String GAME_OVER_MESSAGE = "3개의 숫자를 모두 맞히셨습니다! 게임 끝";
	private static final String RESTART_PROMPT = "게임을 새로 시작하려면 1, 종료하려면 2를 입력하세요.";

	public void printInputPrompt() {
		System.out.print(INPUT_PROMPT);
	}

	public void printHint(HintResult hintResult) {
		System.out.println(hintResult.message());
	}

	public void printGameOver() {
		System.out.println(GAME_OVER_MESSAGE);
	}

	public void printRestartPrompt() {
		System.out.println(RESTART_PROMPT);
	}
}
