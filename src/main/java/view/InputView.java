package view;

import java.util.Scanner;

public class InputView {
	private static final String INPUT_NUMBER_MESSAGE = "숫자를 입력해주세요: ";
	private static final String RESTART_OR_QUIT_MESSAGE = "게임을 새로 시작하려면 1, 종료하려면 2를 입력하세요.";
	private static final Scanner SCANNER = new Scanner(System.in);

	public String readPlayerNumber() {
		System.out.print(INPUT_NUMBER_MESSAGE);
		return SCANNER.nextLine();
	}

	public String readRestartOrQuit() {
		System.out.println(RESTART_OR_QUIT_MESSAGE);
		return SCANNER.nextLine();
	}
}
