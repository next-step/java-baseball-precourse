package baseball.application;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import baseball.domain.exceptions.GameNotStartedException;
import baseball.domain.exceptions.InvalidRestartOptionException;
import baseball.domain.models.ComputerNumbers;
import baseball.domain.models.HintResult;
import baseball.domain.models.PlayerNumbers;

import org.junit.jupiter.api.Test;

class GameServiceTest {
	@Test
	void judge_returns_hint_based_on_generated_numbers() {
		List<Integer> numbers = Arrays.asList(4, 2, 5);
		GameService service = new GameService(new StubComputerNumbers(numbers));

		service.startNewGame();
		HintResult result = service.judge(PlayerNumbers.from("452"));

		assertThat(result.strikeCount()).isEqualTo(1);
		assertThat(result.ballCount()).isEqualTo(2);
	}

	@Test
	void judge_throws_when_game_not_started() {
		GameService service = new GameService(new StubComputerNumbers(Arrays.asList(1, 2, 3)));

		assertThatThrownBy(() -> service.judge(PlayerNumbers.from("123")))
			.isInstanceOf(GameNotStartedException.class);
	}

	@Test
	void isGameOver_returns_true_when_three_strikes() {
		GameService service = new GameService(new StubComputerNumbers(Arrays.asList(1, 2, 3)));

		assertThat(service.isGameOver(new HintResult(3, 0))).isTrue();
	}

	@Test
	void isGameOver_returns_false_when_not_three_strikes() {
		GameService service = new GameService(new StubComputerNumbers(Arrays.asList(1, 2, 3)));

		assertThat(service.isGameOver(new HintResult(2, 1))).isFalse();
	}

	@Test
	void shouldRestart_returns_true_when_input_is_one() {
		GameService service = new GameService(new StubComputerNumbers(Arrays.asList(1, 2, 3)));

		assertThat(service.shouldRestart("1")).isTrue();
	}

	@Test
	void shouldRestart_returns_false_when_input_is_two() {
		GameService service = new GameService(new StubComputerNumbers(Arrays.asList(1, 2, 3)));

		assertThat(service.shouldRestart("2")).isFalse();
	}

	@Test
	void shouldRestart_throws_when_input_is_invalid() {
		GameService service = new GameService(new StubComputerNumbers(Arrays.asList(1, 2, 3)));

		assertThatThrownBy(() -> service.shouldRestart("0"))
			.isInstanceOf(InvalidRestartOptionException.class);
	}

	private static class StubComputerNumbers extends ComputerNumbers {
		private final List<Integer> numbers;

		private StubComputerNumbers(List<Integer> numbers) {
			this.numbers = new ArrayList<>(numbers);
		}

		@Override
		public List<Integer> generate() {
			return new ArrayList<>(numbers);
		}
	}
}
