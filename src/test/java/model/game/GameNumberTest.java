package model.game;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class GameNumberTest {
	@Test
	@DisplayName("문자열 생성: 정상 입력이면 3자리 숫자로 생성된다")
	void createFromString_success() {
		GameNumber gameNumber = new GameNumber("123");

		assertEquals(List.of(1, 2, 3), gameNumber.getNumber());
	}

	@Test
	@DisplayName("리스트 생성: 정상 입력이면 3자리 숫자로 생성된다")
	void createFromList_success() {
		GameNumber gameNumber = new GameNumber(List.of(4, 5, 6));

		assertEquals(List.of(4, 5, 6), gameNumber.getNumber());
	}

	@Test
	@DisplayName("문자열 생성: null이면 예외가 발생한다")
	void createFromString_null_throws() {
		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
			() -> new GameNumber((String)null));

		assertEquals("[ERROR] 숫자는 3자리여야 합니다.", exception.getMessage());
	}

	@Test
	@DisplayName("문자열 생성: 길이가 3이 아니면 예외가 발생한다")
	void createFromString_invalidLength_throws() {
		IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> new GameNumber("12"));

		assertEquals("[ERROR] 숫자는 3자리여야 합니다.", exception.getMessage());
	}

	@Test
	@DisplayName("리스트 생성: 길이가 3이 아니면 예외가 발생한다")
	void createFromList_invalidLength_throws() {
		IllegalArgumentException exception =
			assertThrows(IllegalArgumentException.class, () -> new GameNumber(List.of(1, 2)));

		assertEquals("[ERROR] 숫자는 3자리여야 합니다.", exception.getMessage());
	}

	@Test
	@DisplayName("문자열 생성: 숫자가 아니면 예외가 발생한다")
	void createFromString_notDigit_throws() {
		IllegalArgumentException exception =
			assertThrows(IllegalArgumentException.class, () -> new GameNumber("12a"));

		assertEquals("[ERROR] 숫자만 입력해야 합니다.", exception.getMessage());
	}

	@Test
	@DisplayName("문자열 생성: 0이 포함되면 예외가 발생한다")
	void createFromString_outOfRange_throws() {
		IllegalArgumentException exception =
			assertThrows(IllegalArgumentException.class, () -> new GameNumber("102"));

		assertEquals("[ERROR] 숫자는 1부터 9까지만 가능합니다.", exception.getMessage());
	}

	@Test
	@DisplayName("리스트 생성: 10이 포함되면 예외가 발생한다")
	void createFromList_outOfRange_throws() {
		IllegalArgumentException exception =
			assertThrows(IllegalArgumentException.class, () -> new GameNumber(List.of(1, 2, 10)));

		assertEquals("[ERROR] 숫자는 1부터 9까지만 가능합니다.", exception.getMessage());
	}

	@Test
	@DisplayName("문자열 생성: 중복이 있으면 예외가 발생한다")
	void createFromString_duplicated_throws() {
		IllegalArgumentException exception =
			assertThrows(IllegalArgumentException.class, () -> new GameNumber("112"));

		assertEquals("[ERROR] 숫자는 서로 중복될 수 없습니다.", exception.getMessage());
	}

	@Test
	@DisplayName("리스트 생성: 중복이 있으면 예외가 발생한다")
	void createFromList_duplicated_throws() {
		IllegalArgumentException exception =
			assertThrows(IllegalArgumentException.class, () -> new GameNumber(List.of(7, 7, 1)));

		assertEquals("[ERROR] 숫자는 서로 중복될 수 없습니다.", exception.getMessage());
	}
}
