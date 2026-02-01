package model.game;

public enum GameCommand {
	RESTART("1"),
	QUIT("2");

	private static final String ERROR_INVALID_COMMAND = "1 또는 2를 입력해야 합니다.";

	private final String command;

	GameCommand(String command) {
		this.command = command;
	}

	public static GameCommand from(String input) {
		for (GameCommand command : values()) {
			if (command.command.equals(input)) {
				return command;
			}
		}
		throw new IllegalArgumentException(ERROR_INVALID_COMMAND);
	}

	public boolean isRestart() {
		return this == RESTART;
	}
}
