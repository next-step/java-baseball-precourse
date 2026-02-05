package baseball.domain.models;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

class JudgementTest {
	@Test
	void countStrike_counts_matching_positions() {
		List<Integer> computerNumbers = Arrays.asList(4, 2, 5);
		List<Integer> playerNumbers = Arrays.asList(1, 2, 5);

		Judgement judgement = new Judgement(computerNumbers, playerNumbers);

		assertThat(judgement.countStrike()).isEqualTo(2);
	}

	@Test
	void countBall_counts_only_numbers_in_different_positions() {
		List<Integer> computerNumbers = Arrays.asList(4, 2, 5);
		List<Integer> playerNumbers = Arrays.asList(4, 5, 6);

		Judgement judgement = new Judgement(computerNumbers, playerNumbers);

		assertThat(judgement.countBall()).isEqualTo(1);
	}

	@Test
	void countStrike_and_countBall_return_zero_when_no_matches() {
		List<Integer> computerNumbers = Arrays.asList(4, 2, 5);
		List<Integer> playerNumbers = Arrays.asList(1, 3, 6);

		Judgement judgement = new Judgement(computerNumbers, playerNumbers);

		assertThat(judgement.countStrike()).isZero();
		assertThat(judgement.countBall()).isZero();
	}
}
