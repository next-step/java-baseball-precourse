package camp.nextstep.edu.baseball.domain;

public class Result {
    private final int strikes;
    private final int balls;

    public Result(int strikes, int balls) {
        this.strikes = strikes;
        this.balls = balls;
    }

    public int getStrikes() {
        return strikes;
    }

    public int getBalls() {
        return balls;
    }

    public boolean isNothing() {
        return strikes == 0 && balls == 0;
    }

    public boolean isThreeStrikes() {
        return strikes == 3;
    }
}
