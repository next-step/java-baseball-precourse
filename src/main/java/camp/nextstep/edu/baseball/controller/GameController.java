package camp.nextstep.edu.baseball.controller;

import camp.nextstep.edu.baseball.domain.ComputerNumbers;
import camp.nextstep.edu.baseball.domain.GuessNumbers;
import camp.nextstep.edu.baseball.domain.RestartValidator;
import camp.nextstep.edu.baseball.domain.Result;
import camp.nextstep.edu.baseball.domain.ResultCalculator;
import camp.nextstep.edu.baseball.util.RandomNumberGenerator;
import camp.nextstep.edu.baseball.view.InputView;
import camp.nextstep.edu.baseball.view.OutputView;

public class GameController {
    private final InputView inputView;
    private final OutputView outputView;
    private final RestartValidator restartValidator;
    private final ResultCalculator calculator;
    private final RandomNumberGenerator generator;

    public GameController(InputView inputView, OutputView outputView, RestartValidator restartValidator,
                          ResultCalculator calculator, RandomNumberGenerator generator) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.restartValidator = restartValidator;
        this.calculator = calculator;
        this.generator = generator;
    }

    public void run() {
        boolean running = true;
        while (running) {
            playGame();
            running = askRestart();
        }
    }

    private void playGame() {
        ComputerNumbers answer = ComputerNumbers.generate(generator);
        while (true) {
            GuessNumbers guess = readGuess();
            Result result = calculator.calculate(answer, guess);
            outputView.printResult(result);
            if (result.isThreeStrikes()) {
                outputView.printEndMessage();
                return;
            }
        }
    }

    private GuessNumbers readGuess() {
        while (true) {
            outputView.printGuessPrompt();
            String input = inputView.readLine();
            try {
                return GuessNumbers.from(input);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private boolean askRestart() {
        while (true) {
            outputView.printRestartPrompt();
            String input = inputView.readLine();
            try {
                restartValidator.validateRestart(input);
                return "1".equals(input);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }
}
