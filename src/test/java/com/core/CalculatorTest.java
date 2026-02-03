package com.core;

import static org.assertj.core.api.Assertions.assertThat;

import com.dto.Number;
import com.dto.Score;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class CalculatorTest {

    private static final Calculator calculator = new Calculator();

    private static Stream<Arguments> strikeArguments() {
        return Stream.of(
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(0, 0, 0), 0
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(1, 0, 0), 1
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(0, 2, 0), 1
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(0, 0, 3), 1
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(1, 2, 0), 2
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(1, 0, 3), 2
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(0, 2, 3), 2
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(1, 2, 3), 3
                )
        );
    }

    private static Stream<Arguments> ballArguments() {
        return Stream.of(
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(0, 0, 0), 0
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(0, 1, 0), 1
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(0, 0, 1), 1
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(2, 0, 0), 1
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(0, 0, 2), 1
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(3, 0, 0), 1
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(0, 3, 0), 1
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(0, 1, 2), 2
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(2, 0, 1), 2
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(2, 1, 0), 2
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(0, 3, 1), 2
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(3, 0, 1), 2
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(3, 1, 0), 2
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(0, 3, 2), 2
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(2, 3, 0), 2
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(3, 0, 2), 2
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(3, 1, 2), 3
                )
        );
    }

    private static Stream<Arguments> combinedArguments() {
        return Stream.of(
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(1, 0, 2),
                        1, 1
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(1, 3, 6),
                        1, 1
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(3, 2, 0),
                        1, 1
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(8, 2, 1),
                        1, 1
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(8, 1, 3),
                        1, 1
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(2, 0, 3),
                        1, 1
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(1, 3, 2),
                        1, 2
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(3, 2, 1),
                        1, 2
                ),
                Arguments.of(
                        genNumber(1, 2, 3), genNumber(2, 1, 3),
                        1, 2
                )
        );
    }

    private static Number genNumber(int first, int second, int third) {
        return new Number(first, second, third);
    }

    @ParameterizedTest
    @MethodSource("strikeArguments")
    @DisplayName("두 Number 사이 스트라이크 개수를 계산할 수 있다.")
    void testStrikes(Number gameNumber, Number userNumber, int expectedStrikes) {

        Score result = calculator.calcScore(gameNumber, userNumber);

        assertThat(result).isNotNull();
        assertThat(result.numOfStrikes()).isEqualTo(expectedStrikes);
    }

    @ParameterizedTest
    @MethodSource("ballArguments")
    @DisplayName("두 Number 사이 볼 개수를 계산할 수 있다.")
    void testBalls(Number gameNumber, Number userNumber, int expectedBalls) {

        Score result = calculator.calcScore(gameNumber, userNumber);

        assertThat(result).isNotNull();
        assertThat(result.numOfBalls()).isEqualTo(expectedBalls);
    }

    @ParameterizedTest
    @MethodSource("combinedArguments")
    @DisplayName("두 Number 사이 스트라이크, 볼 개수를 계산할 수 있다.")
    void testCombinedCase(
            Number gameNumber, Number userNumber,
            int expectedStrikes, int expectedBalls
    ) {

        Score result = calculator.calcScore(gameNumber, userNumber);

        assertThat(result).isNotNull();
        assertThat(result.numOfStrikes()).isEqualTo(expectedStrikes);
        assertThat(result.numOfBalls()).isEqualTo(expectedBalls);
    }
}
