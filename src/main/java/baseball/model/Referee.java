package baseball.model;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Referee {
	public GameResult compare(List<Integer> computerNumbers, List<Integer> playerNumbers) {
		int strikeCnt = calculateStrikeCnt(computerNumbers, playerNumbers);
		int strikeAndBallCnt = calculateStrikeAndBallCnt(computerNumbers, playerNumbers);
		int ballCnt = strikeAndBallCnt - strikeCnt;

		return new GameResult(strikeCnt, ballCnt);
	}

	private int calculateStrikeCnt(List<Integer> computerNumbers, List<Integer> playerNumbers) {
		int strikeCnt = 0;

		for (int i = 0; i < playerNumbers.size(); ++i) {
			if (computerNumbers.get(i).equals(playerNumbers.get(i))) {
				strikeCnt++;
			}
		}

		return strikeCnt;
	}

	private int calculateStrikeAndBallCnt(List<Integer> computerNumbers, List<Integer> playerNumbers) {
		int strikeAndBallCnt = 0;

		Set<Integer> computerNumberSet = new HashSet<>(computerNumbers);

		for (Integer number : playerNumbers) {
			if (computerNumberSet.contains(number)) {
				strikeAndBallCnt++;
			}
		}

		return strikeAndBallCnt;
	}
}
