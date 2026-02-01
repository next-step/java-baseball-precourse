package model.game;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class GameCommandTest {
	@Test
	@DisplayName("입력이 1이면 RESTART를 반환한다")
	void from_restart() {
		GameCommand command = GameCommand.from("1");

		assertEquals(GameCommand.RESTART, command);
	}

	@Test
	@DisplayName("입력이 2이면 QUIT를 반환한다")
	void from_quit() {
		GameCommand command = GameCommand.from("2");

		assertEquals(GameCommand.QUIT, command);
	}

	@Test
	@DisplayName("1, 2가 아닌 입력이면 예외를 던진다")
	void from_invalidInput_throws() {
		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> GameCommand.from("3"));

		assertEquals("1 또는 2를 입력해야 합니다.", exception.getMessage());
	}
}
