package baseball;

import baseball.controller.BaseballGameController;

public class BaseballGameApplication {
	public static void main(String[] args) {
		BaseballGameController controller = BaseballGameController.create();
		controller.play();
	}
}
