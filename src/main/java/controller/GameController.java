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
        boolean resume = true;
        while (resume) {
            NormalPlayer player = new NormalPlayer();
            ComputerPlayer computerPlayer = new ComputerPlayer();
            play(player, computerPlayer);
        }
    }

    private void play(NormalPlayer player, ComputerPlayer computerPlayer) {
        computerPlayer.setRandomNumbers();
        Referee referee = new Referee();

        boolean gameOver = false;

        while (!gameOver) {
            int[] userNumbers = receiveValidUserNumbers();
            int[] score = referee.judgeGameScore(player.getNumbers(), computerPlayer.getNumbers());
            gameOver = referee.judgeGameOver(score);
        }


    }

    private int[] receiveValidUserNumbers() {
        while (true) {
            try {
                outputView.printInputMessage();
                return inputView.getUserNumbers();
            } catch (Exception e) {
                outputView.printlnMessage(e.getMessage());
            }
        }
    }
}
