package baseball.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RestartCommandTest {

	@Test
	@DisplayName("입력값 1은 RESTART를 반환한다")
	void ofReturnsRestartWhenInputIsOne() {
		assertThat(RestartCommand.of("1")).isEqualTo(RestartCommand.RESTART);
	}

	@Test
	@DisplayName("입력값 2는 EXIT를 반환한다")
	void ofReturnsExitWhenInputIsTwo() {
		assertThat(RestartCommand.of("2")).isEqualTo(RestartCommand.EXIT);
	}

	@Test
	@DisplayName("유효하지 않은 입력은 예외를 발생시킨다")
	void ofThrowsWhenInputIsInvalid() {
		assertThatThrownBy(() -> RestartCommand.of("0"))
			.isInstanceOf(IllegalArgumentException.class);
		assertThatThrownBy(() -> RestartCommand.of("3"))
			.isInstanceOf(IllegalArgumentException.class);
		assertThatThrownBy(() -> RestartCommand.of(""))
			.isInstanceOf(IllegalArgumentException.class);
		assertThatThrownBy(() -> RestartCommand.of(" 1"))
			.isInstanceOf(IllegalArgumentException.class);
	}
}
