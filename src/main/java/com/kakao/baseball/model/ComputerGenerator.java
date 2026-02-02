package com.kakao.baseball.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ComputerGenerator {
	private static final int NUMBER_COUNT = 3;
	private static final int MAX_NUMBER = 9;

	private final Random random = new Random();

	public BaseballNumbers generate() {
		List<Integer> numbers = new ArrayList<>();

		while (numbers.size() < NUMBER_COUNT) {
			int number = random.nextInt(MAX_NUMBER) + 1;
			addIfNotExists(numbers, number);
		}

		return new BaseballNumbers(numbers.get(0), numbers.get(1), numbers.get(2));
	}

	private void addIfNotExists(List<Integer> numbers, int number) {
		if (numbers.contains(number)) {
			return;
		}
		numbers.add(number);
	}
}
