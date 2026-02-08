package baseball.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Computer {
	private List<Integer> numbers;

	public Computer() {
		this.setRandomNumbers();
	}

	public void setRandomNumbers() {
		List<Integer> generatedNumbers = new ArrayList<>();
		Random random = new Random();

		while (generatedNumbers.size() < 3) {
			int randomNumber = random.nextInt(9) + 1;

			if (!generatedNumbers.contains(randomNumber)) {
				generatedNumbers.add(randomNumber);
			}
		}

		numbers = List.copyOf(generatedNumbers);
	}

	public List<Integer> getNumbers() {
		if (numbers == null) {
			return Collections.emptyList();
		}

		return Collections.unmodifiableList(numbers);
	}
}
