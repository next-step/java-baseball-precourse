import controller.BaseballGameController;
import model.NumberGenerator;
import model.RandomNumberGenerator;
import view.InputView;
import view.OutputView;

public class Application {
	public static void main(String[] args) {
		InputView inputView = new InputView();
		OutputView outputView = new OutputView();
		NumberGenerator numberGenerator = new RandomNumberGenerator();

		BaseballGameController gameController = new BaseballGameController(inputView, outputView, numberGenerator);
		gameController.run();
	}
}
