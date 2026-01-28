package controller;

import domain.player.ComputerPlayer;
import domain.player.NormalPlayer;

public class GameController {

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
    }
}
