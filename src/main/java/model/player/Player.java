package model.player;

import java.util.List;

public class Player {
	private final PlayerNumber playerNumber;

	public Player(String number) {
		this.playerNumber = new PlayerNumber(number);
	}

	public List<Integer> getNumber() {
		return playerNumber.getNumber();
	}
}
