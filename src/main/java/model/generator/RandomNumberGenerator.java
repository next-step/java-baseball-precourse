package model.generator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class RandomNumberGenerator implements NumberGenerator {

	private static final int NUMBER_LENGTH = 3;
	private static final int MIN_DIGIT = 1;
	private static final int MAX_DIGIT = 9;

	private final Random random = new Random();

	@Override
	public List<Integer> generate() {
		List<Integer> availableDigits = new ArrayList<>();
		for (int num = MIN_DIGIT; num <= MAX_DIGIT; num++) {
			availableDigits.add(num);
		}

		Collections.shuffle(availableDigits, random);
		return new ArrayList<>(availableDigits.subList(0, NUMBER_LENGTH));
	}
}
