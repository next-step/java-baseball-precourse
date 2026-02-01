package model;

import java.util.HashSet;
import java.util.Set;

public class Player {
	private static final int NUMBER_LENGTH = 3;
	private static final int MIN_NUMBER = 1;
	private static final int MAX_NUMBER = 9;

	private static final String ERROR_INVALID_LENGTH = "[ERROR] 숫자는 3자리여야 합니다.";
	private static final String ERROR_NOT_A_DIGIT = "[ERROR] 숫자만 입력해야 합니다.";
	private static final String ERROR_INVALID_RANGE = "[ERROR] 숫자는 1부터 9까지만 가능합니다.";
	private static final String ERROR_DUPLICATED_DIGIT = "[ERROR] 숫자는 서로 중복될 수 없습니다.";

	public void validateNumber(String number) {
		validateLength(number);

		Set<Character> uniqueNumbers = new HashSet<>();
		for (char num : number.toCharArray()) {
			validateIsNumber(num);
			validateNumRange(num);
			uniqueNumbers.add(num);
		}

		validateDuplication(uniqueNumbers);
	}

	private static void validateLength(String number) {
		if (number == null || number.length() != NUMBER_LENGTH) {
			throw new IllegalArgumentException(ERROR_INVALID_LENGTH);
		}
	}

	private static void validateIsNumber(char num) {
		if (!Character.isDigit(num)) {
			throw new IllegalArgumentException(ERROR_NOT_A_DIGIT);
		}
	}

	private static void validateNumRange(char num) {
		int digit = num - '0';
		if (digit < MIN_NUMBER || digit > MAX_NUMBER) {
			throw new IllegalArgumentException(ERROR_INVALID_RANGE);
		}
	}

	private static void validateDuplication(Set<Character> uniqueNumbers) {
		if (uniqueNumbers.size() != NUMBER_LENGTH) {
			throw new IllegalArgumentException(ERROR_DUPLICATED_DIGIT);
		}
	}
}
