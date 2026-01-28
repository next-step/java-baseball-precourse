package controller;

import model.Referee;
import model.player.ComputerPlayer;
import model.player.NormalPlayer;
import view.InputView;
import view.OutputView;

public class GameController {

    private final InputView inputView;
    private final OutputView outputView;

    public GameController(InputView inputView, OutputView outputView) {
        this.inputView = inputView;
        this.outputView = outputView;
    }

    public void start() {
        while (true) {
            NormalPlayer player = new NormalPlayer();
            ComputerPlayer computerPlayer = new ComputerPlayer();
            play(player, computerPlayer);
            outputView.printFinishMessage();
            int validResume = getValidResume();
            if (validResume != 1) {
                return;
            }
        }
    }

    private void play(NormalPlayer player, ComputerPlayer computerPlayer) {
        computerPlayer.setRandomNumbers();
        Referee referee = new Referee();

        boolean gameOver = false;

        while (!gameOver) {
            player.updateNumbers(getValidUserNumbers());
            int[] score = referee.judgeGameScore(player.getNumbers(), computerPlayer.getNumbers());
            outputView.printResultMessage(score[0], score[1]);
            gameOver = referee.judgeGameOver(score);
        }

    }

    private int[] getValidUserNumbers() {
        while (true) {
            try {
                outputView.printInputMessage();
                return inputView.getUserNumbers();
            } catch (Exception e) {
                outputView.printlnMessage(e.getMessage());
            }
        }
    }

    private int getValidResume() {
        while (true) {
            try {
                outputView.printResumeMessage();
                return inputView.getResumeOption();
            } catch (Exception e) {
                outputView.printlnMessage(e.getMessage());
            }
        }
    }
}
