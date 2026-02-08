package baseball.model;

public enum RestartCommand {
	RESTART("1"),
	EXIT("2");

	private final String command;

	RestartCommand(String command) {
		this.command = command;
	}

	public static RestartCommand of(String input) {
		if ("1".equals(input)) {
			return RestartCommand.RESTART;
		}
		if ("2".equals(input)) {
			return RestartCommand.EXIT;
		}

		throw new IllegalArgumentException("유효하지 않은 실행 명렵입니다. (유효값: 1 or 2)");
	}
}
