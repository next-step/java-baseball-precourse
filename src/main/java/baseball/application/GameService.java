package baseball.application;

import java.util.List;

import baseball.domain.exceptions.GameNotStartedException;
import baseball.domain.exceptions.InvalidRestartOptionException;
import baseball.domain.models.ComputerNumbers;
import baseball.domain.models.HintResult;
import baseball.domain.models.Judgement;
import baseball.domain.models.PlayerNumbers;

public class GameService {
	private final ComputerNumbers computerNumbers;
	private List<Integer> answerNumbers;

	public GameService(ComputerNumbers computerNumbers) {
		this.computerNumbers = computerNumbers;
	}

	public void startNewGame() {
		answerNumbers = computerNumbers.generate();
	}

	public HintResult judge(PlayerNumbers playerNumbers) {
		validateStarted();
		Judgement judgement = new Judgement(answerNumbers, playerNumbers.numbers());
		return new HintResult(judgement.countStrike(), judgement.countBall());
	}

	public boolean isGameOver(HintResult hintResult) {
		return hintResult.strikeCount() == 3;
	}

	public boolean shouldRestart(String input) {
		validateRestartOption(input);
		return isRestartOption(input);
	}

	private void validateStarted() {
		if (answerNumbers != null) {
			return;
		}
		throw new GameNotStartedException("게임을 먼저 시작해주세요.");
	}

	private void validateRestartOption(String input) {
		if (input == null) {
			throw new InvalidRestartOptionException();
		}
		if (isRestartOption(input)) {
			return;
		}
		if (isExitOption(input)) {
			return;
		}
		throw new InvalidRestartOptionException();
	}

	private boolean isRestartOption(String input) {
		return "1".equals(input);
	}

	private boolean isExitOption(String input) {
		return "2".equals(input);
	}
}
