package com.kakao.baseball.view;

import java.util.Scanner;

import com.kakao.baseball.model.Result;

public class BaseballView {

	private static final String INPUT_MESSAGE = "숫자를 입력해주세요 : ";
	private static final String GAME_END_MESSAGE =
		"3개의 숫자를 모두 맞히셨습니다! 게임 끝\n게임을 새로 시작하려면 1, 종료하려면 2를 입력하세요.";
	private static final String INPUT_ERROR_MESSAGE =
		"[ERROR] 잘못된 입력입니다. 중복없이 3자리 숫자를 1~9 범위로 입력해주세요.";
	private static final String RESTART_ERROR_MESSAGE =
		"[ERROR] 잘못된 입력입니다. 게임을 새로 시작하려면 1, 종료하려면 2를 입력하세요.";

	private final Scanner scanner = new Scanner(System.in);

	public String readGuess() {
		System.out.print(INPUT_MESSAGE);
		return scanner.nextLine();
	}

	public void printResult(Result result) {
		if (isNothing(result)) {
			System.out.println("낫싱");
			return;
		}
		System.out.println(formatResult(result));
	}

	public void printGameEnd() {
		System.out.println(GAME_END_MESSAGE);
	}

	public String readRestartCommand() {
		return scanner.nextLine();
	}

	public void printInputError() {
		System.out.println(INPUT_ERROR_MESSAGE);
	}

	public void printRestartError() {
		System.out.println(RESTART_ERROR_MESSAGE);
	}

	private boolean isNothing(Result result) {
		return result.getStrike() == 0 && result.getBall() == 0;
	}

	private String formatResult(Result result) {
		String message = "";
		message = appendStrike(message, result);
		message = appendBall(message, result);
		return message.trim();
	}

	private String appendStrike(String message, Result result) {
		if (result.getStrike() == 0) {
			return message;
		}
		return message + result.getStrike() + "스트라이크 ";
	}

	private String appendBall(String message, Result result) {
		if (result.getBall() == 0) {
			return message;
		}
		return message + result.getBall() + "볼";
	}
}
