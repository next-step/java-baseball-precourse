package baseball.domain.models;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import org.junit.jupiter.api.Test;

class ComputerNumbersTest {
	@Test
	void generate_returns_three_unique_numbers_between_one_and_nine() {
		ComputerNumbers computerNumbers = new ComputerNumbers(new Random(1));

		List<Integer> numbers = computerNumbers.generate();

		assertThat(numbers).hasSize(3);
		Set<Integer> uniqueNumbers = new HashSet<>(numbers);
		assertThat(uniqueNumbers).hasSize(3);
		for (int number : numbers) {
			assertThat(number).isBetween(1, 9);
		}
	}
}
