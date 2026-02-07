package baseball.model;
import java.util.List;

public class BaseballNumbers {
    private final List<Integer> numbers;

    public BaseballNumbers(List<Integer> numbers) {
        this.numbers = numbers;
    }

    public GameResult compare(BaseballNumbers other) {
        int strikes = 0;
        int balls = 0;

        for (int i = 0; i < numbers.size(); i++) {
            if (isStrike(other, i)) {
                strikes++;
                continue;
            }
            if (isBall(other, i)) balls++;
        }

        return new GameResult(strikes, balls);
    }

    private boolean isStrike(BaseballNumbers other, int index) {
        return this.numbers.get(index).equals(other.numbers.get(index));
    }

    private boolean isBall(BaseballNumbers other, int index) {
        return other.numbers.contains(this.numbers.get(index));
    }
}