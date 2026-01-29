package baseball.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class BaseballResultTest {
	@Test
	void calculateStrikeAndBall() {
		BaseballNumber answer = BaseballNumber.from("425");
		BaseballNumber guess = BaseballNumber.from("456");

		BaseballResult result = BaseballResult.of(answer, guess);

		assertThat(result.strike()).isEqualTo(1);
		assertThat(result.ball()).isEqualTo(1);
	}

	@Test
	void calculateNothing() {
		BaseballNumber answer = BaseballNumber.from("425");
		BaseballNumber guess = BaseballNumber.from("789");

		BaseballResult result = BaseballResult.of(answer, guess);

		assertThat(result.isNothing()).isTrue();
	}

	@Test
	void detectGameEnd() {
		BaseballNumber answer = BaseballNumber.from("123");
		BaseballNumber guess = BaseballNumber.from("123");

		BaseballResult result = BaseballResult.of(answer, guess);

		assertThat(result.isGameEnd()).isTrue();
	}
}
