package baseball.domain;

public class Score {
    private final int strike;
    private final int ball;

    public Score(int strike, int ball) {
        this.strike = strike;
        this.ball = ball;
    }

    public int getStrike() {
        return strike;
    }

    public boolean isFinished() {
        return strike == 3;
    }

    @Override
    public String toString() {
        if (strike == 0 && ball == 0) return "낫싱";
        if (strike == 0) return ball + "볼";
        if (ball == 0) return strike + "스트라이크";
        return ball + "볼 " + strike + "스트라이크";
    }
}