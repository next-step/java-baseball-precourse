package model;

import java.util.ArrayList;
import java.util.List;

public class Computer {
	private static final int NUMBER_LENGTH = 3;
	private final List<Integer> number;

	public Computer(NumberGenerator numberGenerator) {
		this.number = numberGenerator.generate();
	}

	public Result calculate(String playerNumber) {
		List<Integer> playerNumbers = toDigits(playerNumber);

		int strikes = countStrikes(playerNumbers);
		int balls = countBalls(playerNumbers) - strikes;

		return new Result(strikes, balls);
	}

	private List<Integer> toDigits(String number) {
		List<Integer> digits = new ArrayList<>(NUMBER_LENGTH);
		for (char num : number.toCharArray()) {
			digits.add(num - '0');
		}
		return digits;
	}

	private int countStrikes(List<Integer> playerNumbers) {
		int strikes = 0;
		for (int i = 0; i < NUMBER_LENGTH; i++) {
			if (number.get(i).equals(playerNumbers.get(i))) {
				strikes++;
			}
		}
		return strikes;
	}

	private int countBalls(List<Integer> playerNumbers) {
		int balls = 0;
		for (int num : playerNumbers) {
			if (number.contains(num)) {
				balls++;
			}
		}
		return balls;
	}
}
