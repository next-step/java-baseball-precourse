package baseball.model;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CompareResultTest {

	@Test
	@DisplayName("스트라이크/볼 개수가 음수면 예외가 발생한다")
	void rejectNegativeCounts() {
		assertThatThrownBy(() -> new CompareResult(3, -1, 0))
				.isInstanceOf(RuntimeException.class);

		assertThatThrownBy(() -> new CompareResult(3, 0, -1))
				.isInstanceOf(RuntimeException.class);
	}

	@Test
	@DisplayName("스트라이크/볼 개수가 전체 길이를 초과하면 예외가 발생한다")
	void rejectCountsGreaterThanLength() {
		assertThatThrownBy(() -> new CompareResult(3, 4, 0))
				.isInstanceOf(RuntimeException.class);

		assertThatThrownBy(() -> new CompareResult(3, 0, 4))
				.isInstanceOf(RuntimeException.class);
	}
}
