package baseball.view;

import baseball.domain.BaseballResult;

public class OutputView {
	public void printResult(BaseballResult result) {
		System.out.println(formatResult(result));
	}

	public void printGameEnd() {
		System.out.println("3개의 숫자를 모두 맞히셨습니다! 게임 끝");
	}

	public void printError(String message) {
		System.out.println("[ERROR] " + message);
	}

	private String formatResult(BaseballResult result) {
		if (result.isNothing()) {
			return "낫싱";
		}
		StringBuilder builder = new StringBuilder();
		appendStrike(builder, result.strike());
		appendBall(builder, result.ball());
		return builder.toString().trim();
	}

	private void appendStrike(StringBuilder builder, int strike) {
		if (strike == 0) {
			return;
		}
		builder.append(strike).append("스트라이크");
	}

	private void appendBall(StringBuilder builder, int ball) {
		if (ball == 0) {
			return;
		}
		appendSpaceIfNeeded(builder);
		builder.append(ball).append("볼");
	}

	private void appendSpaceIfNeeded(StringBuilder builder) {
		if (builder.isEmpty()) {
			return;
		}
		builder.append(' ');
	}
}
