package controller;

import model.computer.Computer;
import model.game.GameCommand;
import model.game.Result;
import model.generator.NumberGenerator;
import model.player.PlayerNumber;
import view.InputView;
import view.OutputView;

public class BaseballGameController {
	private final InputView inputView;
	private final OutputView outputView;
	private final NumberGenerator numberGenerator;

	public BaseballGameController(InputView inputView, OutputView outputView, NumberGenerator numberGenerator) {
		this.inputView = inputView;
		this.outputView = outputView;
		this.numberGenerator = numberGenerator;
	}

	public void run() {
		do {
			start();
		} while (shouldRestart());
	}

	private void start() {
		Computer computer = new Computer(numberGenerator);
		Result result;

		do {
			PlayerNumber playerNumber = getPlayerNumber();
			result = computer.calculate(playerNumber.getNumber());
			outputView.printResult(result);
		} while (result.strikes() != 3);

		outputView.printGameClearMessage();
	}

	private boolean shouldRestart() {
		while (true) {
			try {
				String input = inputView.readRestartOrQuit();
				return GameCommand.from(input).isRestart();
			} catch (IllegalArgumentException e) {
				outputView.printErrorMessage(e.getMessage());
			}
		}
	}

	private PlayerNumber getPlayerNumber() {
		while (true) {
			try {
				String input = inputView.readPlayerNumber();
				return new PlayerNumber(input);
			} catch (IllegalArgumentException e) {
				outputView.printErrorMessage(e.getMessage());
			}
		}
	}
}
