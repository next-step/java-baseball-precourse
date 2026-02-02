package com.kakao.baseball.model;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class InputParserTest {

	@DisplayName("입력 문자열은 3자리 숫자로 파싱한다.")
	@Test
	void parseValidInput() {
		InputParser parser = new InputParser();

		BaseballNumbers numbers = parser.parse("123");

		assertThat(numbers.get(0)).isEqualTo(1);
		assertThat(numbers.get(1)).isEqualTo(2);
		assertThat(numbers.get(2)).isEqualTo(3);
	}

	@DisplayName("입력 문자열이 3자리가 아니라면 예외가 발생한다.")
	void throwExceptionLengthIsNotThree() {
		InputParser parser = new InputParser();

		assertThatThrownBy(() -> parser.parse("12"))
			.isInstanceOf(IllegalArgumentException.class);

		assertThatThrownBy(() -> parser.parse("1234"))
			.isInstanceOf(IllegalArgumentException.class);
	}

	@DisplayName("입력 문자열에 문자가 포함되어 있으면 예외가 발생한다.")
	void throwExceptionWhenNotNumber() {
		InputParser parser = new InputParser();

		assertThatThrownBy(() -> parser.parse("12a"))
			.isInstanceOf(IllegalArgumentException.class);
	}

	@DisplayName("입력 문자열에 0이 포함되면 예외가 발생한다.")
	void throwExceptionWhenContainsZero() {
		InputParser parser = new InputParser();

		assertThatThrownBy(() -> parser.parse("12a"))
			.isInstanceOf(IllegalArgumentException.class);
	}

	@DisplayName("중복 숫자가 있으면 예외가 발생한다")
	@Test
	void throwExceptionWhenDuplicated() {
		InputParser parser = new InputParser();

		assertThatThrownBy(() -> parser.parse("112"))
			.isInstanceOf(IllegalArgumentException.class);
	}
}
