package camp.nextstep.edu.baseball.domain;

import java.util.List;

public class ResultCalculator {
    public Result calculate(ComputerNumbers answer, GuessNumbers guess) {
        List<Integer> answerNumbers = answer.getNumbers();
        List<Integer> guessNumbers = guess.getNumbers();
        int strikes = countStrikes(answerNumbers, guessNumbers);
        int balls = countBalls(answerNumbers, guessNumbers);
        return new Result(strikes, balls);
    }

    private int countStrikes(List<Integer> answer, List<Integer> guess) {
        int strikes = 0;
        for (int i = 0; i < answer.size(); i++) {
            if (isStrike(answer, guess, i)) {
                strikes++;
            }
        }
        return strikes;
    }

    private int countBalls(List<Integer> answer, List<Integer> guess) {
        int balls = 0;
        for (int i = 0; i < guess.size(); i++) {
            if (isStrike(answer, guess, i)) {
                continue;
            }
            if (answer.contains(guess.get(i))) {
                balls++;
            }
        }
        return balls;
    }

    private boolean isStrike(List<Integer> answer, List<Integer> guess, int index) {
        return answer.get(index).equals(guess.get(index));
    }
}
