package model.game;

public record Result(int strikes, int balls) {

	private static final String NOTHING_MESSAGE = "낫싱";
	private static final String STRIKE_SUFFIX = "스트라이크";
	private static final String BALL_SUFFIX = "볼";

	@Override
	public String toString() {
		if (isNothing()) {
			return NOTHING_MESSAGE;
		}

		StringBuilder sb = new StringBuilder();
		if (strikes > 0) {
			sb.append(strikes).append(STRIKE_SUFFIX);
		}

		if (balls > 0) {
			if (!sb.isEmpty()) {
				sb.append(" ");
			}
			sb.append(balls).append(BALL_SUFFIX);
		}

		return sb.toString();
	}

	public boolean isNothing() {
		return strikes == 0 && balls == 0;
	}
}
