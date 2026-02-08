package baseball.view;

import baseball.model.CompareResult;

public class OutputView {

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
}
