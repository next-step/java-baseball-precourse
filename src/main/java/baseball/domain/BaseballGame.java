package baseball.domain;

import java.util.List;

public class BaseballGame {
    private final Computer computer;

    public BaseballGame() {
        this.computer = new Computer();
    }

    public Score playRound(Player player) {
        List<Integer> computerNumbers = computer.getNumbers();
        List<Integer> playerNumbers = player.getNumbers();
        return Referee.compare(computerNumbers, playerNumbers);
    }
}
