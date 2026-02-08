package baseball.model.generator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import baseball.model.Digits;

class RandomDigitsGeneratorTest {

	@Test
	@DisplayName("요청한 길이의 Digits를 생성한다")
	void generateCreatesDigitsWithRequestedLength() {
		RandomDigitsGenerator generator = new RandomDigitsGenerator();

		Digits digits = generator.generate(3);

		assertThat(digits.getLength()).isEqualTo(3);
	}

	@Test
	@DisplayName("요청 길이가 1~9 범위를 벗어나면 예외가 발생한다")
	void rejectInvalidLength() {
		RandomDigitsGenerator generator = new RandomDigitsGenerator();

		assertThatThrownBy(() -> generator.generate(0))
				.isInstanceOf(RuntimeException.class);

		assertThatThrownBy(() -> generator.generate(10))
				.isInstanceOf(RuntimeException.class);
	}
}
