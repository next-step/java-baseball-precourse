package model.generator;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class RandomNumberGeneratorTest {
	private static final int TEST_COUNT = 100;
	private static final int NUMBER_LENGTH = 3;
	private static final int MIN_DIGIT = 1;
	private static final int MAX_DIGIT = 9;

	@Test
	@DisplayName("랜덤 숫자 생성은 항상 3자리, 1~9 범위, 중복 없는 숫자를 생성한다")
	void generateValidRandomNumbers() {
		RandomNumberGenerator generator = new RandomNumberGenerator();

		for (int i = 0; i < TEST_COUNT; i++) {
			List<Integer> numbers = generator.generate();

			// 길이 검증
			assertEquals(NUMBER_LENGTH, numbers.size());

			// 범위 검증
			for (int num : numbers) {
				assertTrue(num >= MIN_DIGIT && num <= MAX_DIGIT);
			}

			// 중복 검증
			Set<Integer> uniqueNumbers = new HashSet<>(numbers);
			assertEquals(NUMBER_LENGTH, uniqueNumbers.size());
		}
	}
}
