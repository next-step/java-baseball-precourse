package camp.nextstep.edu.baseball.domain;

import java.util.ArrayList;
import java.util.List;

public class GuessNumbers {
    private static final int GUESS_LENGTH = 3;

    private final List<Integer> numbers;

    private GuessNumbers(List<Integer> numbers) {
        this.numbers = numbers;
    }

    public static GuessNumbers from(String input) {
        validate(input);
        return new GuessNumbers(parse(input));
    }

    public List<Integer> getNumbers() {
        return new ArrayList<>(numbers);
    }

    private static void validate(String input) {
        validateNotNullOrEmpty(input);
        validateLength(input);
        validateDigitsOnly(input);
        validateNoZero(input);
        validateNoDuplicate(input);
    }

    private static List<Integer> parse(String input) {
        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < input.length(); i++) {
            numbers.add(Character.getNumericValue(input.charAt(i)));
        }
        return numbers;
    }

    private static void validateNotNullOrEmpty(String input) {
        if (input == null || input.isEmpty()) {
            throw error();
        }
    }

    private static void validateLength(String input) {
        if (input.length() != GUESS_LENGTH) {
            throw error();
        }
    }

    private static void validateDigitsOnly(String input) {
        for (int i = 0; i < input.length(); i++) {
            if (!Character.isDigit(input.charAt(i))) {
                throw error();
            }
        }
    }

    private static void validateNoZero(String input) {
        for (int i = 0; i < input.length(); i++) {
            if (input.charAt(i) == '0') {
                throw error();
            }
        }
    }

    private static void validateNoDuplicate(String input) {
        boolean[] used = new boolean[10];
        for (int i = 0; i < input.length(); i++) {
            int number = Character.getNumericValue(input.charAt(i));
            if (used[number]) {
                throw error();
            }
            used[number] = true;
        }
    }

    private static IllegalArgumentException error() {
        return new IllegalArgumentException(ErrorMessages.INVALID_INPUT);
    }
}
