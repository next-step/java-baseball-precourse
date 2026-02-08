package baseball.view;

public class ErrorConsoleView implements ConsoleView {
    private final String errorMessage;

    public ErrorConsoleView(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    @Override
    public String asString() {
        return "[ERROR] " + errorMessage + "\n";
    }
}
