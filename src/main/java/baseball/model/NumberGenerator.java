package baseball.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class NumberGenerator {
	private static final int TARGET_SIZE = 3;
	private final Random random = new Random();

	public List<Integer> createRandomNumbers() {
		List<Integer> numbers = new ArrayList<>();
		while (numbers.size() < TARGET_SIZE) {
			int randomNumber = generateRandomNumber();
			addIfUnique(numbers, randomNumber);
		}
		return numbers;
	}

	private int generateRandomNumber() {
		// nextInt(9)는 0~8을 반환하므로 +1을 해서 1~9로 만듭니다.
		return random.nextInt(9) + 1;
	}

	private void addIfUnique(List<Integer> numbers, int number) {
		if (!numbers.contains(number)) {
			numbers.add(number);
		}
	}
}