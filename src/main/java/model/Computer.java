package model;

import java.util.List;

public class Computer {
	private static final int NUMBER_LENGTH = 3;
	private final List<Integer> number;

	public Computer(NumberGenerator numberGenerator) {
		this.number = numberGenerator.generate();
	}
}
