package baseball;

import java.util.HashSet;
import java.util.Set;

public class InputValidator {

    public void validate(String input) {
        validateLength(input);
        validateNumeric(input);
        validateRange(input);
        validateUnique(input);
    }

    private void validateLength(String input) {
        if (input.length() != 3) {
            throw new IllegalArgumentException("[ERROR] 3자리의 숫자를 입력해야 합니다.");
        }
    }

    private void validateNumeric(String input) {
        if (!input.matches("\\d+")) {
            throw new IllegalArgumentException("[ERROR] 숫자만 입력해야 합니다.");
        }
    }

    private void validateRange(String input) {
        if (input.contains("0")) {
            throw new IllegalArgumentException("[ERROR] 1에서 9 사이의 숫자여야 합니다.");
        }
    }

    private void validateUnique(String input) {
        Set<Character> uniqueChars = new HashSet<>();
        for (char c : input.toCharArray()) {
            uniqueChars.add(c);
        }

        if (uniqueChars.size() != 3) {
            throw new IllegalArgumentException("[ERROR] 서로 다른 숫자를 입력해야 합니다.");
        }
    }

    public void validateRestart(String input) {
        if (!input.equals("1") && !input.equals("2")) {
            throw new IllegalArgumentException("[ERROR] 1 또는 2를 입력해야 합니다.");
        }
    }
}
