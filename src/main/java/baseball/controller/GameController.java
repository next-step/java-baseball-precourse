package baseball.controller;

import java.util.List;

import baseball.model.Computer;
import baseball.model.GameResult;
import baseball.model.Player;
import baseball.model.Referee;
import baseball.model.RestartCommand;
import baseball.view.InputView;
import baseball.view.OutputView;

public class GameController {

	private final InputView inputView;
	private final Referee referee;
	private final Player player;
	private final Computer computer;

	public GameController() {
		this.inputView = new InputView();
		this.referee = new Referee();
		this.player = new Player();
		this.computer = new Computer();
	}

	public void run() {
		RestartCommand restartCommand;
		do {
			playGame();
			restartCommand = getPlayerRestartCommand();
		} while (RestartCommand.RESTART.equals(restartCommand));
	}

	private void playGame() {
		computer.setRandomNumbers();

		GameResult gameResult;
		do {
			getPlayerValidInput();
			gameResult = referee.compare(computer.getNumbers(), player.getNumbers());
			OutputView.printGameResult(gameResult);
		} while (!gameResult.isThreeStrikes());
	}

	private void getPlayerValidInput() {
		while (true) {
			try {
				List<Integer> numbers = inputView.readPlayerNumbers();
				player.setNumbers(numbers);
				break;
			} catch (IllegalArgumentException e) {
				System.out.println("[ERROR] " + e.getMessage());
			}
		}
	}

	private RestartCommand getPlayerRestartCommand() {
		while (true) {
			try {
				return inputView.readRestartCommand();
			} catch (IllegalArgumentException e) {
				System.out.println("[ERROR] " + e.getMessage());
			}
		}
	}
}
