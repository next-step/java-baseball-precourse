package baseball.view;

import baseball.model.GameResult;

public class OutputView {
	public void printStartMessage() {
		System.out.println("숫자 야구 게임을 시작합니다.");
	}

	public void printResult(GameResult result) {
		if (result.getStrikes() == 0 && result.getBalls() == 0) {
			System.out.println("낫싱");
			return;
		}

		StringBuilder sb = new StringBuilder();
		if (result.getBalls() > 0) {
			sb.append(result.getBalls()).append("볼 ");
		}
		if (result.getStrikes() > 0) {
			sb.append(result.getStrikes()).append("스트라이크");
		}
		System.out.println(sb.toString().trim());
	}

	public void printGameEnd() {
		System.out.println("3개의 숫자를 모두 맞히셨습니다! 게임 종료");
	}

	public void printErrorMessage(String message) {
		System.out.println("[ERROR] " + message);
	}
}