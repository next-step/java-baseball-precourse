package camp.nextstep.edu.baseball.domain;

public class RestartValidator {

    public void validateRestart(String input) {
        validateNotNullOrEmpty(input);
        if (!"1".equals(input) && !"2".equals(input)) {
            throw error();
        }
    }

    private void validateNotNullOrEmpty(String input) {
        if (input == null || input.isEmpty()) {
            throw error();
        }
    }

    private IllegalArgumentException error() {
        return new IllegalArgumentException(ErrorMessages.INVALID_INPUT);
    }
}
