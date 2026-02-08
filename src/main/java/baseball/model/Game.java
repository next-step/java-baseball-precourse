package baseball.model;

import baseball.model.generator.AbstractDigitsGenerator;

public class Game {

	private final int digitsLength;
	private final AbstractDigitsGenerator generator;
	private Digits target;

	public Game(int digitsLength, AbstractDigitsGenerator generator) {
		validate(digitsLength);
		this.digitsLength = digitsLength;
		this.generator = generator;
		this.target = this.generator.generate(this.digitsLength);
	}

	public void reset() {
		target = generator.generate(digitsLength);
	}

	private void validate(int digitsLength) {
		if (digitsLength < 1 || digitsLength > 9) {
			throw new RuntimeException("야구 게임의 자리수는 1부터 9사이어야 합니다.");
		}
	}
}
