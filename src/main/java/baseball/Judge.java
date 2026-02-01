package baseball;

import java.util.List;

public class Judge {

    public String compare(List<Integer> computer, List<Integer> user) {
        int strikes = countStrikes(computer, user);
        int balls = countBalls(computer, user);

        if (strikes == 0 && balls == 0) {
            return "낫싱";
        }
        return printResult(balls, strikes);
    }

    private int countStrikes(List<Integer> computer, List<Integer> user) {
        int strikes = 0;
        for (int i = 0; i < computer.size(); i++) {
            if (computer.get(i).equals(user.get(i))) {
                strikes++;
            }
        }
        return strikes;
    }

    private int countBalls(List<Integer> computer, List<Integer> user) {
        int balls = 0;
        for (int i = 0; i < computer.size(); i++) {
            if (!computer.get(i).equals(user.get(i)) && computer.contains(user.get(i))) {
                balls++;
            }
        }
        return balls;
    }

    private String printResult(int balls, int strikes) {
        StringBuilder sb = new StringBuilder();
        if (balls > 0) {
            sb.append(balls).append("볼 ");
        }
        if (strikes > 0) {
            sb.append(strikes).append("스트라이크");
        }
        return sb.toString().trim();
    }
}
