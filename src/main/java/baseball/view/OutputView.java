package baseball.view;

import baseball.model.GameResult;

public class OutputView {
	private static final String STRIKE_SUFFIX = "스트라이크";
	private static final String BALL_SUFFIX = "볼";
	private static final String NOTHING_MESSAGE = "낫싱";

	public static void printGameResult(GameResult result) {
		if (isGameFinished(result)) {
			printEndMessage();
			return;
		}

		if (isNothingResult(result)) {
			System.out.println(NOTHING_MESSAGE);
			return;
		}

		printNormalResult(result);
	}

	private static boolean isGameFinished(GameResult result) {
		return result.isThreeStrikes();
	}

	private static boolean isNothingResult(GameResult result) {
		return result.isNothing();
	}

	private static void printNormalResult(GameResult result) {
		printStrikeAndBallMessage(result.getStrikes(), result.getBalls());
	}

	private static void printStrikeAndBallMessage(int strikes, int balls) {
		if (strikes > 0) {
			System.out.print(strikes + STRIKE_SUFFIX + " ");
		}
		if (balls > 0) {
			System.out.print(balls + BALL_SUFFIX);
		}
		System.out.println();
	}

	public static void printEndMessage() {
		System.out.println("3개의 숫자를 모두 맞히셨습니다! 게임 끝");
		System.out.println("게임을 새로 시작하려면 1, 종료하려면 2를 입력하세요.");
	}
}
