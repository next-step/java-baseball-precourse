package model.player;

import java.util.List;

import model.game.GameNumber;

public class Player {
	private final GameNumber gameNumber;

	public Player(String number) {
		this.gameNumber = new GameNumber(number);
	}

	public List<Integer> getNumber() {
		return gameNumber.getNumber();
	}
}
