package baseball;

import java.util.Scanner;

import baseball.controller.GameController;
import baseball.model.Game;
import baseball.model.generator.AbstractDigitsGenerator;
import baseball.model.generator.RandomDigitsGenerator;
import baseball.view.InputView;
import baseball.view.OutputView;

public class Application {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		InputView inputView = new InputView(scanner);
		OutputView outputView = new OutputView();
		AbstractDigitsGenerator generator = new RandomDigitsGenerator();
		Game game = new Game(3, generator);
		GameController controller = new GameController(game, inputView, outputView);

		controller.play();
	}
}
