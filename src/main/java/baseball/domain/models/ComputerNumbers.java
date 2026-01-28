package baseball.domain.models;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ComputerNumbers {
	private final Random random;

	public ComputerNumbers() {
		this(new Random());
	}

	public ComputerNumbers(Random random) {
		this.random = random;
	}

	public List<Integer> generate() {
		List<Integer> numbers = new ArrayList<>();
		while (numbers.size() < 3) {
			int candidate = random.nextInt(9) + 1;
			if (numbers.contains(candidate)) {
				continue;
			}
			numbers.add(candidate);
		}
		return numbers;
	}
}
