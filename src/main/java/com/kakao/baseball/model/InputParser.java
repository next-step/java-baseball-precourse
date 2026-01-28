package com.kakao.baseball.model;

public class InputParser {

	public BaseballNumbers parse(String input) {
		validateLength(input);
		validateDigit(input);

		int first = toNumber(input.charAt(0));
		int second = toNumber(input.charAt(1));
		int third = toNumber(input.charAt(2));

		validateRange(first);
		validateRange(second);
		validateRange(third);
		validateDuplicate(first, second, third);

		return new BaseballNumbers(first, second, third);
	}

	private void validateLength(String input) {
		if (input.length() != 3)
			throw new IllegalArgumentException();
	}

	private void validateDigit(String input) {
		for (int i = 0; i < input.length(); i++) {
			if (!Character.isDigit(input.charAt(i)))
				throw new IllegalArgumentException();
		}
	}

	private int toNumber(char d) {
		return d - '0';
	}

	private void validateRange(int num) {
		if (num < 1 || num > 9)
			throw new IllegalArgumentException();
	}

	private void validateDuplicate(int first, int second, int third) {
		if (first == second || first == third || second == third)
			throw new IllegalArgumentException();
	}
}
