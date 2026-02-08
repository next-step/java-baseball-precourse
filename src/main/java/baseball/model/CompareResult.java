package baseball.model;

public record CompareResult(int length, int strike, int ball) {

	public CompareResult {
		validate(length, strike, ball);
	}

	private void validate(int length, int strike, int ball) {
		if (strike < 0 || ball < 0) {
			throw new RuntimeException("야구 숫자 비교 결과가 음수이면 안됩니다.");
		}
		if (length < strike || length < ball) {
			throw new RuntimeException("strike, ball 개수가 숫자 개수보다 많으면 안됩니다.");
		}
	}
}
