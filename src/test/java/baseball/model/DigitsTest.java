package baseball.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class DigitsTest {

	@Test
	@DisplayName("1~9 사이를 벗어난 숫자가 포함되면 예외가 발생한다")
	void rejectOutOfRangeNumber() {
		assertThatThrownBy(() -> new Digits(List.of(0, 2, 3)))
				.isInstanceOf(RuntimeException.class);

		assertThatThrownBy(() -> new Digits(List.of(1, 2, 10)))
				.isInstanceOf(RuntimeException.class);
	}

	@Test
	@DisplayName("중복된 숫자가 포함되면 예외가 발생한다")
	void rejectDuplicateNumbers() {
		assertThatThrownBy(() -> new Digits(List.of(1, 2, 2)))
				.isInstanceOf(RuntimeException.class);
	}

	@Test
	@DisplayName("비교 결과로 스트라이크와 볼 개수를 반환한다")
	void compareToCountsStrikeAndBall() {
		Digits answer = new Digits(List.of(4, 2, 5));
		Digits guess = new Digits(List.of(1, 2, 4));

		CompareResult result = answer.compareTo(guess);

		assertThat(result.strike()).isEqualTo(1);
		assertThat(result.ball()).isEqualTo(1);
	}

	@Test
	@DisplayName("길이가 다르면 비교할 수 없다")
	void compareToRejectDifferentLength() {
		Digits answer = new Digits(List.of(1, 2, 3));
		Digits guess = new Digits(List.of(4, 5, 6, 7));

		assertThatThrownBy(() -> answer.compareTo(guess))
				.isInstanceOf(RuntimeException.class);
	}
}
