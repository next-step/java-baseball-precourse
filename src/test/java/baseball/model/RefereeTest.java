package baseball.model;

import static org.assertj.core.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RefereeTest {

	private final Referee referee = new Referee();

	@Test
	@DisplayName("스트라이크와 볼을 정확히 계산한다")
	void compareCalculatesStrikesAndBalls() {
		List<Integer> computer = Arrays.asList(4, 2, 5);
		List<Integer> player = Arrays.asList(4, 5, 6);

		GameResult result = referee.compare(computer, player);

		assertThat(result.getStrikes()).isEqualTo(1);
		assertThat(result.getBalls()).isEqualTo(1);
	}

	@Test
	@DisplayName("일치하는 숫자가 없으면 낫싱이다")
	void compareReturnsNothingWhenNoMatches() {
		List<Integer> computer = Arrays.asList(4, 2, 5);
		List<Integer> player = Arrays.asList(1, 7, 8);

		GameResult result = referee.compare(computer, player);

		assertThat(result.getStrikes()).isEqualTo(0);
		assertThat(result.getBalls()).isEqualTo(0);
	}

	@Test
	@DisplayName("모두 일치하면 3스트라이크이다")
	void compareReturnsThreeStrikesWhenAllMatch() {
		List<Integer> computer = Arrays.asList(4, 2, 5);
		List<Integer> player = Arrays.asList(4, 2, 5);

		GameResult result = referee.compare(computer, player);

		assertThat(result.getStrikes()).isEqualTo(3);
		assertThat(result.getBalls()).isEqualTo(0);
		assertThat(result.isThreeStrikes()).isTrue();
	}

	@Test
	@DisplayName("볼만 있는 경우를 계산한다")
	void compareReturnsOnlyBallsWhenAllDigitsMatchDifferentPositions() {
		List<Integer> computer = Arrays.asList(1, 2, 3);
		List<Integer> player = Arrays.asList(3, 1, 2);

		GameResult result = referee.compare(computer, player);

		assertThat(result.getStrikes()).isEqualTo(0);
		assertThat(result.getBalls()).isEqualTo(3);
	}

	@Test
	@DisplayName("스트라이크만 있는 경우를 계산한다")
	void compareReturnsOnlyStrikesWhenPositionsMatch() {
		List<Integer> computer = Arrays.asList(7, 8, 9);
		List<Integer> player = Arrays.asList(7, 8, 9);

		GameResult result = referee.compare(computer, player);

		assertThat(result.getStrikes()).isEqualTo(3);
		assertThat(result.getBalls()).isEqualTo(0);
	}

	@Test
	@DisplayName("스트라이크 1개, 볼 0개를 계산한다")
	void compareReturnsSingleStrikeNoBalls() {
		List<Integer> computer = Arrays.asList(1, 2, 3);
		List<Integer> player = Arrays.asList(1, 4, 5);

		GameResult result = referee.compare(computer, player);

		assertThat(result.getStrikes()).isEqualTo(1);
		assertThat(result.getBalls()).isEqualTo(0);
	}
}
