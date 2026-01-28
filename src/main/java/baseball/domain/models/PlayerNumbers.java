package baseball.domain.models;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import baseball.domain.exceptions.InvalidPlayerNumbersException;

public class PlayerNumbers {
	private static final int REQUIRED_LENGTH = 3;
	private static final int MIN_NUMBER = 1;
	private static final int MAX_NUMBER = 9;
	private final List<Integer> numbers;

	private PlayerNumbers(List<Integer> numbers) {
		this.numbers = numbers;
	}

	public static PlayerNumbers from(String input) {
		return new PlayerNumbers(parseNumbers(input));
	}

	public List<Integer> numbers() {
		return new ArrayList<>(numbers);
	}

	private static List<Integer> parseNumbers(String input) {
		validateNotNull(input);
		validateLength(input);
		List<Integer> numbers = new ArrayList<>();
		Set<Integer> uniqueNumbers = new HashSet<>();
		for (int index = 0; index < input.length(); index++) {
			int number = parseDigit(input, index);
			validateNumber(number);
			validateDuplicate(uniqueNumbers, number);
			numbers.add(number);
		}
		return numbers;
	}

	private static void validateNotNull(String input) {
		if (input == null) {
			throw new InvalidPlayerNumbersException("입력값을 제공해야 해요.");
		}
	}

	private static void validateLength(String input) {
		if (input.length() != REQUIRED_LENGTH) {
			throw new InvalidPlayerNumbersException("입력은 3자리여야 해요.");
		}
	}

	private static int parseDigit(String input, int index) {
		char value = input.charAt(index);
		if (Character.isDigit(value)) {
			return Character.getNumericValue(value);
		}
		throw new InvalidPlayerNumbersException("입력은 숫자만 포함해야 해요.");
	}

	private static void validateNumber(int number) {
		if (number < MIN_NUMBER || number > MAX_NUMBER) {
			throw new InvalidPlayerNumbersException("각 자리는 1부터 9 사이여야 해요.");
		}
	}

	private static void validateDuplicate(Set<Integer> uniqueNumbers, int number) {
		if (uniqueNumbers.add(number)) {
			return;
		}
		throw new InvalidPlayerNumbersException("숫자는 중복되면 안 돼요.");
	}
}
