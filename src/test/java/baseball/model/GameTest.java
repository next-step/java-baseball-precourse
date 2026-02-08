package baseball.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import baseball.model.generator.AbstractDigitsGenerator;

class GameTest {

	@Test
	@DisplayName("게임 자리수가 1~9 범위를 벗어나면 예외가 발생한다")
	void rejectInvalidGameLength() {
		AbstractDigitsGenerator generator = new QueueDigitsGenerator(new Digits(List.of(1, 2, 3)));

		assertThatThrownBy(() -> new Game(0, generator))
				.isInstanceOf(RuntimeException.class);
		assertThatThrownBy(() -> new Game(10, generator))
				.isInstanceOf(RuntimeException.class);
	}

	@Test
	@DisplayName("입력 길이가 게임 자리수와 다르면 예외가 발생한다")
	void rejectDifferentInputLength() {
		AbstractDigitsGenerator generator = new QueueDigitsGenerator(new Digits(List.of(1, 2, 3)));
		Game game = new Game(3, generator);

		assertThatThrownBy(() -> game.compare(List.of(1, 2)))
				.isInstanceOf(RuntimeException.class);
		assertThatThrownBy(() -> game.compare(List.of(1, 2, 3, 4)))
				.isInstanceOf(RuntimeException.class);
	}

	@Test
	@DisplayName("비교 결과로 스트라이크와 볼 개수를 반환한다")
	void compareReturnsStrikeAndBall() {
		AbstractDigitsGenerator generator = new QueueDigitsGenerator(new Digits(List.of(4, 2, 5)));
		Game game = new Game(3, generator);

		CompareResult result = game.compare(List.of(1, 2, 4));

		assertThat(result.strike()).isEqualTo(1);
		assertThat(result.ball()).isEqualTo(1);
	}

	@Test
	@DisplayName("게임을 초기화하면 새로운 목표 숫자를 사용한다")
	void resetRegeneratesTargetDigits() {
		AbstractDigitsGenerator generator = new QueueDigitsGenerator(
				new Digits(List.of(1, 2, 3)),
				new Digits(List.of(4, 5, 6))
		);
		Game game = new Game(3, generator);

		CompareResult first = game.compare(List.of(1, 2, 3));
		game.reset();
		CompareResult second = game.compare(List.of(1, 2, 3));

		assertThat(first.strike()).isEqualTo(3);
		assertThat(first.ball()).isEqualTo(0);
		assertThat(second.strike()).isEqualTo(0);
		assertThat(second.ball()).isEqualTo(0);
	}

	private static class QueueDigitsGenerator extends AbstractDigitsGenerator {

		private final Deque<Digits> queue = new ArrayDeque<>();

		public QueueDigitsGenerator(Digits... digits) {
			queue.addAll(Arrays.asList(digits));
		}

		@Override
		protected Digits doGenerate(int length) {
			if (queue.isEmpty()) {
				throw new RuntimeException("테스트용 숫자가 부족합니다.");
			}
			return queue.removeFirst();
		}
	}
}
