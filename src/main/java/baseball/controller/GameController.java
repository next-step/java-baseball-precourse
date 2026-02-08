package baseball.controller;

import java.util.ArrayList;
import java.util.List;

import baseball.model.CompareResult;
import baseball.model.Game;
import baseball.view.InputView;

public class GameController {

	private final Game game;
	private final InputView inputView;

	public GameController(Game game, InputView inputView) {
		this.game = game;
		this.inputView = inputView;
	}

	public void play() {
		try {
			System.out.println(compareOnce().toString());
		} catch (RuntimeException exception) {
			System.out.println(exception.getMessage());
		}
	}

	private CompareResult compareOnce() {
		String input = inputView.readDigits();
		List<Integer> digits = parseDigits(input);
		return game.compare(digits);
	}

	private List<Integer> parseDigits(String input) {
		List<Integer> numbers = new ArrayList<>();
		for (int i = 0; i < input.length(); i++) {
			char digit = input.charAt(i);
			validateDigit(digit);
			numbers.add(digit - '0');
		}
		return numbers;
	}

	private void validateDigit(char digit) {
		if (digit < '0' || digit > '9') {
			throw new RuntimeException("숫자만 입력해 주세요");
		}
	}
}
