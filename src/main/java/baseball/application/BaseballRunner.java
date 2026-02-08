package baseball.application;

import baseball.config.AppConfig;
import baseball.controller.BaseballController;
import baseball.model.Answer;
import baseball.model.GameCommand;
import baseball.model.Score;
import baseball.utils.ConsoleInputReader;
import baseball.view.*;

public class BaseballRunner {
    private final BaseballController baseballController;
    private final ConsoleInputReader input;
    private final ConsoleViewRenderer renderer;

    public BaseballRunner(AppConfig config) {
        this.baseballController = config.baseballController();
        this.input = config.inputReader();
        this.renderer = config.viewRenderer();
    }

    public void run() {
        while (true) {
            playOneGame(Answer.random());

            if (isEnd()) {
                return;
            }
        }
    }

    private void playOneGame(Answer answer) {
        while (true) {
            if (playOneTurn(answer)) {
                break;
            }
        }
    }

    private boolean playOneTurn(Answer answer) {
        renderer.render(new InputConsoleView());
        String inputNumber = input.readLine();

        try {
            Score score = baseballController.guess(answer, inputNumber);
            renderer.render(new ResultConsoleView(score));

            if (score.isAllStrike()) {
                renderer.render(new EndConsoleView(score));
                return true;
            }
        } catch (IllegalArgumentException e) {
            renderer.render(new ErrorConsoleView(e.getMessage()));
        }
        return false;
    }

    private boolean isEnd() {
        while (true) {
            try {
                GameCommand cmd = baseballController.decideNextAction(input.readLine());
                return cmd == GameCommand.EXIT;
            } catch (IllegalArgumentException e) {
                renderer.render(new ErrorConsoleView(e.getMessage()));
            }
        }
    }
}
