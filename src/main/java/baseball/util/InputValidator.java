package baseball.util;

import java.util.HashSet;
import java.util.Set;

public class InputValidator {

	private static final int NUMBER_LENGTH = 3;

	public void validatePlayerNumbers(String input) {
		if (input == null || input.length() != NUMBER_LENGTH) {
			throw new IllegalArgumentException("3자리의 서로 다른 숫자를 입력해야 합니다.");
		}

		Set<Character> uniqueChars = new HashSet<>();
		for (char c : input.toCharArray()) {
			if (c < '1' || c > '9') {
				throw new IllegalArgumentException("1에서 9까지의 숫자로만 입력해야 합니다.");
			}
			if (!uniqueChars.add(c)) {
				throw new IllegalArgumentException("중복되지 않은 숫자를 입력해야 합니다.");
			}
		}
	}
}
