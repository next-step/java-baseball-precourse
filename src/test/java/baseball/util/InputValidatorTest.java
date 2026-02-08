package baseball.util;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class InputValidatorTest {

	private final InputValidator validator = new InputValidator();

	@Test
	@DisplayName("정상 입력은 예외를 발생시키지 않는다")
	void validInputDoesNotThrow() {
		validator.validatePlayerNumbers("123");
		validator.validatePlayerNumbers("987");
	}

	@Test
	@DisplayName("입력 길이가 3이 아니면 예외를 발생시킨다")
	void throwsWhenLengthIsNotThree() {
		assertThatThrownBy(() -> validator.validatePlayerNumbers("12"))
			.isInstanceOf(IllegalArgumentException.class);
		assertThatThrownBy(() -> validator.validatePlayerNumbers("1234"))
			.isInstanceOf(IllegalArgumentException.class);
	}

	@Test
	@DisplayName("입력이 null이면 예외를 발생시킨다")
	void throwsWhenInputIsNull() {
		assertThatThrownBy(() -> validator.validatePlayerNumbers(null))
			.isInstanceOf(IllegalArgumentException.class);
	}

	@Test
	@DisplayName("숫자가 아니거나 0이 포함되면 예외를 발생시킨다")
	void throwsWhenContainsNonDigitOrZero() {
		assertThatThrownBy(() -> validator.validatePlayerNumbers("10a"))
			.isInstanceOf(IllegalArgumentException.class);
		assertThatThrownBy(() -> validator.validatePlayerNumbers("023"))
			.isInstanceOf(IllegalArgumentException.class);
	}

	@Test
	@DisplayName("중복된 숫자가 있으면 예외를 발생시킨다")
	void throwsWhenHasDuplicateDigits() {
		assertThatThrownBy(() -> validator.validatePlayerNumbers("112"))
			.isInstanceOf(IllegalArgumentException.class);
		assertThatThrownBy(() -> validator.validatePlayerNumbers("121"))
			.isInstanceOf(IllegalArgumentException.class);
		assertThatThrownBy(() -> validator.validatePlayerNumbers("211"))
			.isInstanceOf(IllegalArgumentException.class);
	}
}
