package baseball.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ComputerTest {

	@Test
	@DisplayName("컴퓨터는 3개의 난수를 갖는다")
	void generatesThreeDistinctNumbersBetweenOneAndNine() {
		Computer computer = new Computer();
		computer.setRandomNumbers();

		List<Integer> numbers = computer.getNumbers();

		assertThat(numbers).hasSize(3);

		Set<Integer> unique = new HashSet<>();
		for (Integer number : numbers) {
			assertThat(number).isBetween(1, 9);
			unique.add(number);
		}
		assertThat(unique).hasSize(3);
	}

	@Test
	@DisplayName("생성 직후에도 3개의 숫자를 반환한다")
	void constructorInitializesNumbers() {
		Computer computer = new Computer();

		List<Integer> numbers = computer.getNumbers();

		assertThat(numbers).hasSize(3);
	}

	@Test
	@DisplayName("반환된 숫자 리스트는 수정할 수 없다")
	void getNumbersReturnsUnmodifiableList() {
		Computer computer = new Computer();

		List<Integer> numbers = computer.getNumbers();

		assertThatThrownBy(() -> numbers.add(1))
			.isInstanceOf(UnsupportedOperationException.class);
	}
}
