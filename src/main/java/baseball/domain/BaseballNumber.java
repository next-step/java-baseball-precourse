package baseball.domain;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public record BaseballNumber(List<Integer> digits) {
	public static BaseballNumber from(String input) {
		return new BaseballNumber(validateDigits(input));
	}

	public static BaseballNumber random() {
		Random random = new Random();
		List<Integer> digits = new ArrayList<>();
		while (digits.size() < 3) {
			int digit = random.nextInt(9) + 1;
			if (digits.contains(digit)) {
				continue;
			}
			digits.add(digit);
		}
		return new BaseballNumber(digits);
	}

	private static List<Integer> validateDigits(String input) {
		if (input == null) {
			throw new IllegalArgumentException("입력이 비어있습니다.");
		}
		String value = input.trim();
		if (value.length() != 3) {
			throw new IllegalArgumentException("입력은 3자리 숫자여야 합니다.");
		}
		List<Integer> digits = new ArrayList<>();
		Set<Integer> unique = new HashSet<>();
		for (int i = 0; i < value.length(); i++) {
			char ch = value.charAt(i);
			if (!Character.isDigit(ch)) {
				throw new IllegalArgumentException("입력은 숫자만 가능합니다.");
			}
			int digit = ch - '0';
			if (digit == 0) {
				throw new IllegalArgumentException("0은 사용할 수 없습니다.");
			}
			if (!unique.add(digit)) {
				throw new IllegalArgumentException("중복된 숫자가 있습니다.");
			}
			digits.add(digit);
		}
		return digits;
	}

}
