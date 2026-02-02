package com.kakao.baseball.model;

import java.util.List;

public class BaseballNumbers {
	private final List<Integer> numbers;

	public BaseballNumbers(int first, int second, int third) {
		this.numbers = List.of(first, second, third);
	}

	public int size() {
		return numbers.size();
	}

	public int get(int idx) {
		return numbers.get(idx);
	}

	public boolean contains(int num) {
		return numbers.contains(num);
	}
}
