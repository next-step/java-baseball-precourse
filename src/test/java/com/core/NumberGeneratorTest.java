package com.core;

import static org.assertj.core.api.Assertions.assertThat;

import com.dto.Number;
import java.util.Random;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class NumberGeneratorTest {

    private static final int TEST_SIZE = 100,
            lowerBoundInclusive = 1,
            upperBoundExclusive = 10;
    private static final NumberGenerator randNumberGenerator
            = new NumberGenerator(
            new Random(), lowerBoundInclusive, upperBoundExclusive
    );

    @Test
    @DisplayName("1 부터 9 까지 서로 다른 수로 이루어진 3 자리 수를 생성할 수 있다.")
    void getRandomNumber() {
        for (int i = 0; i < TEST_SIZE; i++) {
            Number result = randNumberGenerator.getRandomNumber();

            assertThat(result).isNotNull().hasNoNullFieldsOrProperties();

            int first = result.first();
            int second = result.second();
            int third = result.third();

            assertThat(first).isNotEqualTo(second);
            assertThat(second).isNotEqualTo(third);
            assertThat(first).isNotEqualTo(third);
        }
    }
}
