package baseball.domain.models;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;

import baseball.domain.exceptions.InvalidPlayerNumbersException;

import org.junit.jupiter.api.Test;

class PlayerNumbersTest {
	@Test
	void from_parses_three_digits() {
		PlayerNumbers playerNumbers = PlayerNumbers.from("123");

		List<Integer> numbers = playerNumbers.numbers();

		assertThat(numbers).containsExactly(1, 2, 3);
	}

	@Test
	void from_throws_when_length_is_not_three() {
		assertThatThrownBy(() -> PlayerNumbers.from("12"))
			.isInstanceOf(InvalidPlayerNumbersException.class);
	}

	@Test
	void from_throws_when_contains_non_digit() {
		assertThatThrownBy(() -> PlayerNumbers.from("12a"))
			.isInstanceOf(InvalidPlayerNumbersException.class);
	}

	@Test
	void from_throws_when_contains_zero() {
		assertThatThrownBy(() -> PlayerNumbers.from("102"))
			.isInstanceOf(InvalidPlayerNumbersException.class);
	}

	@Test
	void from_throws_when_contains_duplicates() {
		assertThatThrownBy(() -> PlayerNumbers.from("112"))
			.isInstanceOf(InvalidPlayerNumbersException.class);
	}
}
