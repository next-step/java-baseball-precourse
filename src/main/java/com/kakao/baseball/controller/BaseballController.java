package com.kakao.baseball.controller;

import com.kakao.baseball.model.BaseballNumbers;
import com.kakao.baseball.model.ComputerGenerator;
import com.kakao.baseball.model.InputParser;
import com.kakao.baseball.model.Judge;
import com.kakao.baseball.model.Result;
import com.kakao.baseball.view.BaseballView;

public class BaseballController {

	private static final int RESTART = 1;
	private static final int EXIT = 2;

	private final BaseballView view;
	private final ComputerGenerator generator;
	private final InputParser parser;
	private final Judge judge;

	public BaseballController(BaseballView view, ComputerGenerator generator, InputParser parser, Judge judge) {
		this.view = view;
		this.generator = generator;
		this.parser = parser;
		this.judge = judge;
	}

	public void run() {
		while (true) {
			playOneGame();
			if (isExit()) {
				return;
			}
		}
	}

	private void playOneGame() {
		BaseballNumbers computer = generator.generate();
		while (true) {
			Result result = playOneTurn(computer);
			if (isThreeStrike(result)) {
				view.printGameEnd();
				return;
			}
		}
	}

	private Result playOneTurn(BaseballNumbers computer) {
		BaseballNumbers guess = readGuessNumbers();
		Result result = judge.judge(computer, guess);
		view.printResult(result);
		return result;
	}

	private BaseballNumbers readGuessNumbers() {
		while (true) {
			try {
				return parser.parse(view.readGuess());
			} catch (IllegalArgumentException e) {
				view.printInputError();
			}
		}
	}

	private boolean isThreeStrike(Result result) {
		return result.getStrike() == 3;
	}

	private boolean isExit() {
		while (true) {
			try {
				int command = parseCommand(view.readRestartCommand());
				return command == EXIT;
			} catch (IllegalArgumentException e) {
				view.printRestartError();
			}
		}
	}

	private int parseCommand(String input) {
		int command = Integer.parseInt(input);
		validateCommand(command);
		return command;
	}

	private void validateCommand(int command) {
		if (command == RESTART) {
			return;
		}
		if (command == EXIT) {
			return;
		}
		throw new IllegalArgumentException();
	}
}
