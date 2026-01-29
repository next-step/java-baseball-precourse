package baseball.domain;

public record BaseballResult(int strike, int ball) {
	public static BaseballResult of(BaseballNumber computer, BaseballNumber guess) {
		int strike = 0;
		int ball = 0;
		for (int i = 0; i < computer.digits().size(); i++) {
			int guessDigit = guess.digits().get(i);
			if (computer.digits().get(i).equals(guessDigit)) {
				strike++;
				continue;
			}
			if (computer.digits().contains(guessDigit)) {
				ball++;
			}
		}
		return new BaseballResult(strike, ball);
	}

	public boolean isNothing() {
		return strike == 0 && ball == 0;
	}

	public boolean isGameEnd() {
		return strike == 3;
	}
}
