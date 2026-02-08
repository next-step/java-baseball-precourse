package baseball.model.generator;

import baseball.model.Digits;

public abstract class AbstractDigitsGenerator {

	public final Digits generate(int length) {
		validateLength(length);
		return doGenerate(length);
	}

	protected abstract Digits doGenerate(int length);

	private void validateLength(int length) {
		if (length < 1 || length > 9) {
			throw new RuntimeException("숫자 길이는 1부터 9까지만 가능합니다.");
		}
	}
}
