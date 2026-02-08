package baseball.view;

import java.util.Scanner;

public class InputView {

	private static final String INPUT_MESSAGE = "숫자를 입력해주세요 : ";
	private static final String GAME_COMMAND_MESSAGE = "게임을 새로 시작하려면 1, 종료하려면 2를 입력하세요.";

	private final Scanner scanner;

	public InputView(Scanner scanner) {
		this.scanner = scanner;
	}

	public String readDigits() {
		System.out.print(INPUT_MESSAGE);
		return scanner.nextLine();
	}

	public int readGameCommand() {
		System.out.println(GAME_COMMAND_MESSAGE);
		return parseInteger(scanner.nextLine());
	}

	private int parseInteger(String input) {
		try {
			return Integer.parseInt(input);
		} catch (NumberFormatException exception) {
			throw new RuntimeException("1 또는 2를 입력해 주세요.");
		}
	}
}
