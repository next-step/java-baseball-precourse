package baseball.model;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class GameResultTest {

	@Test
	@DisplayName("getter가 스트라이크와 볼 값을 반환한다")
	void gettersReturnValues() {
		GameResult result = new GameResult(2, 1);

		assertThat(result.getStrikes()).isEqualTo(2);
		assertThat(result.getBalls()).isEqualTo(1);
	}

	@Test
	@DisplayName("isThreeStrikes는 스트라이크가 3일 때만 true이다")
	void isThreeStrikesIsTrueOnlyWhenStrikesAreThree() {
		assertThat(new GameResult(3, 0).isThreeStrikes()).isTrue();
		assertThat(new GameResult(2, 1).isThreeStrikes()).isFalse();
	}

	@Test
	@DisplayName("isNothing은 스트라이크와 볼이 모두 0일 때만 true이다")
	void isNothingIsTrueOnlyWhenNoMatches() {
		assertThat(new GameResult(0, 0).isNothing()).isTrue();
		assertThat(new GameResult(1, 0).isNothing()).isFalse();
		assertThat(new GameResult(0, 1).isNothing()).isFalse();
	}
}
