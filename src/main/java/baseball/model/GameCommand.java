package baseball.model;

public enum GameCommand {
    RESTART("1"),
    EXIT("2");

    private final String code;

    GameCommand(String code) {
        this.code = code;
    }

    public static GameCommand from(String rawInput) {
        String input = rawInput.trim();

        for (GameCommand command : values()) {
            if (command.code.equals(input)) {
                return command;
            }
        }
        throw new IllegalArgumentException("1(재시작) 또는 2(종료)를 입력하세요.");
    }

    public String getCode() {
        return code;
    }
}
