package baseball.model;

public class GameResult {
	private int strikes;
	private int balls;

	public GameResult(int strikes, int balls) {
		this.strikes = strikes;
		this.balls = balls;
	}

	public boolean isThreeStrikes() {
		return strikes == 3;
	}

	public boolean isNothing() {
		return strikes == 0 && balls == 0;
	}

	public int getStrikes() {
		return this.strikes;
	}

	public int getBalls() {
		return this.balls;
	}
}
