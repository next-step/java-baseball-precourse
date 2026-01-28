package com.kakao.baseball.model;

public class Judge {

	public Result judge(BaseballNumbers computer, BaseballNumbers user) {
		int strike = countStrike(computer, user);
		int ball = countBall(computer, user, strike);
		return new Result(strike, ball);
	}

	private int countStrike(BaseballNumbers computer, BaseballNumbers user) {
		int strike = 0;

		for (int i = 0; i < computer.size(); i++) {
			if (computer.get(i) == user.get(i))
				++strike;
		}
		return strike;
	}

	private int countBall(BaseballNumbers computer, BaseballNumbers user, int strike) {
		int matchCount = countMatch(computer, user);
		return matchCount - strike;
	}

	private int countMatch(BaseballNumbers computer, BaseballNumbers user) {
		int matchCount = 0;

		for (int i = 0; i < computer.size(); i++) {
			if (computer.contains(user.get(i)))
				++matchCount;
		}
		return matchCount;
	}
}
