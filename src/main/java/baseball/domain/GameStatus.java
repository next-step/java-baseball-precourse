package baseball.domain;

public enum GameStatus {
    RESTART("1"),
    EXIT("2");

    private final String command;

    GameStatus(String command) {
        this.command = command;
    }

    public static GameStatus from(String input) {
        for (GameStatus status : values()) {
            if (status.command.equals(input)) {
                return status;
            }
        }
        throw new IllegalArgumentException("[ERROR] 1 또는 2만 입력 가능합니다.");
    }

    public boolean isRestart() {
        return this == RESTART;
    }
}