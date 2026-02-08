package baseball.view;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import baseball.model.RestartCommand;
import baseball.util.InputValidator;

public class InputView {

	private final InputValidator validator;
	private final Scanner scanner;

	public InputView() {
		this.scanner = new Scanner(System.in);
		this.validator = new InputValidator();
	}

	public List<Integer> readPlayerNumbers() {
		System.out.print("숫자를 입력해주세요 : ");
		String input = scanner.nextLine();
		validator.validatePlayerNumbers(input);

		List<Integer> numbers = new ArrayList<>();
		for (char c : input.toCharArray()) {
			numbers.add(c - '0');
		}
		return numbers;
	}

	public RestartCommand readRestartCommand() {
		String input = scanner.nextLine();
		return RestartCommand.of(input);
	}
}
