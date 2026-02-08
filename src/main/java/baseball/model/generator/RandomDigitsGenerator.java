package baseball.model.generator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import baseball.model.Digits;

public class RandomDigitsGenerator extends AbstractDigitsGenerator {

	@Override
	protected Digits doGenerate(int length) {
		List<Integer> numbers = createShuffledNumbers();
		return new Digits(numbers.subList(0, length));
	}

	private List<Integer> createShuffledNumbers() {
		List<Integer> numbers = new ArrayList<>();
		for (int i = 1; i <= 9; i++) {
			numbers.add(i);
		}
		Collections.shuffle(numbers);
		return numbers;
	}
}
