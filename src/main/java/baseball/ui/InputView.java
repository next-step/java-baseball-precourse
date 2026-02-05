package baseball.ui;

import java.util.Scanner;

public class InputView {
	private final Scanner scanner;

	public InputView() {
		this.scanner = new Scanner(System.in);
	}

	public String readNumbers() {
		return readLine();
	}

	public String readRestartOption() {
		return readLine();
	}

	private String readLine() {
		if (!scanner.hasNextLine()) {
			return "";
		}
		return scanner.nextLine().trim();
	}
}
