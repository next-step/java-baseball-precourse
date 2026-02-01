package model.computer;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import model.game.Result;
import model.generator.TestNumberGenerator;

public class ComputerTest {
	@Test
	@DisplayName("정답 123, 입력 123이면 3스트라이크 0볼")
	void calculateAllStrike() {
		Computer computer = new Computer(new TestNumberGenerator(List.of(1, 2, 3)));

		Result result = computer.calculate(List.of(1, 2, 3));

		assertEquals(3, result.strikes());
		assertEquals(0, result.balls());
	}

	@Test
	@DisplayName("정답 123, 입력 145이면 1볼")
	void calculateOneBall() {
		Computer computer = new Computer(new TestNumberGenerator(List.of(1, 2, 3)));

		Result result = computer.calculate(List.of(1, 4, 5));

		assertEquals(1, result.balls());
		assertEquals(0, result.strikes());
	}

	@Test
	@DisplayName("정답 123, 입력 132이면 1스트라이크 2볼")
	void calculateStrikeAndBalls() {
		Computer computer = new Computer(new TestNumberGenerator(List.of(1, 2, 3)));

		Result result = computer.calculate(List.of(1, 3, 2));

		assertEquals(1, result.strikes());
		assertEquals(2, result.balls());
	}

	@Test
	@DisplayName("정답 123, 입력 456이면 0스트라이크 0볼")
	void calculateNothing() {
		Computer computer = new Computer(new TestNumberGenerator(List.of(1, 2, 3)));

		Result result = computer.calculate(List.of(4, 5, 6));

		assertEquals(0, result.strikes());
		assertEquals(0, result.balls());
	}
}
