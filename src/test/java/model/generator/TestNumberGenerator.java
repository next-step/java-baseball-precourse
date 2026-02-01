package model.generator;

import java.util.List;

public class TestNumberGenerator implements NumberGenerator {
	private final List<Integer> fixed;

	public TestNumberGenerator(List<Integer> fixed) {
		this.fixed = fixed;
	}

	@Override
	public List<Integer> generate() {
		return fixed;
	}
}
