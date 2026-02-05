package baseball.controller;

import baseball.domain.*;
import baseball.view.*;
import baseball.domain.BaseballGame;

public class BaseballController {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();

    public void play() {
        do {
            runGame();
        } while (isRestartRequested());
    }

    private void runGame() {
        BaseballGame game = new BaseballGame();
        Score score;
        do {
            Player player = enrollPlayer();
            score = game.playRound(player);
            outputView.printScore(score.toString());
        } while (!score.isFinished());

        outputView.printGameEnd();
    }

    private Player enrollPlayer() {
        try {
            outputView.printInputRequest();
            return new Player(inputView.readNumbers());
        } catch (IllegalArgumentException e) {
            outputView.printError(e.getMessage());
            return enrollPlayer();
        }
    }

    private boolean isRestartRequested() {
        try {
            String input = inputView.readNumbers();
            GameStatus status = GameStatus.from(input);
            return status.isRestart();
        } catch (IllegalArgumentException e) {
            outputView.printError(e.getMessage());
            return isRestartRequested();
        }
    }
}
