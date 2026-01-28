package baseball.domain.models;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import baseball.domain.exceptions.InvalidHintResultException;

import org.junit.jupiter.api.Test;

class HintResultTest {
	@Test
	void message_returns_nothing_when_no_strike_and_ball() {
		HintResult hintResult = new HintResult(0, 0);

		assertThat(hintResult.message()).isEqualTo("낫싱");
	}

	@Test
	void message_returns_ball_only() {
		HintResult hintResult = new HintResult(0, 2);

		assertThat(hintResult.message()).isEqualTo("2볼");
	}

	@Test
	void message_returns_strike_only() {
		HintResult hintResult = new HintResult(1, 0);

		assertThat(hintResult.message()).isEqualTo("1스트라이크");
	}

	@Test
	void message_returns_strike_and_ball_with_space() {
		HintResult hintResult = new HintResult(1, 1);

		assertThat(hintResult.message()).isEqualTo("1스트라이크 1볼");
	}

	@Test
	void constructor_throws_when_negative_count() {
		assertThatThrownBy(() -> new HintResult(-1, 0))
			.isInstanceOf(InvalidHintResultException.class);
	}

	@Test
	void constructor_throws_when_count_exceeds_three() {
		assertThatThrownBy(() -> new HintResult(4, 0))
			.isInstanceOf(InvalidHintResultException.class);
	}

	@Test
	void constructor_throws_when_total_exceeds_three() {
		assertThatThrownBy(() -> new HintResult(2, 2))
			.isInstanceOf(InvalidHintResultException.class);
	}
}
