package model.game;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ResultTest {
	@Test
	@DisplayName("스트라이크와 볼이 모두 0이면 낫싱이다")
	void nothing() {
		Result result = new Result(0, 0);

		assertTrue(result.isNothing());
		assertEquals("낫싱", result.toString());
	}

	@Test
	@DisplayName("스트라이크만 있으면 스트라이크만 출력한다")
	void onlyStrike() {
		Result result = new Result(2, 0);

		assertFalse(result.isNothing());
		assertEquals("2스트라이크", result.toString());
	}

	@Test
	@DisplayName("볼만 있으면 볼만 출력한다")
	void onlyBall() {
		Result result = new Result(0, 1);

		assertFalse(result.isNothing());
		assertEquals("1볼", result.toString());
	}

	@Test
	@DisplayName("스트라이크와 볼이 모두 있으면 공백으로 구분해서 출력한다")
	void strikeAndBall() {
		Result result = new Result(1, 2);

		assertFalse(result.isNothing());
		assertEquals("1스트라이크 2볼", result.toString());
	}
}
