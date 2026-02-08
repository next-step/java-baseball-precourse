package camp.nextstep.edu.baseball.domain;

import camp.nextstep.edu.baseball.util.RandomNumberGenerator;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ResultCalculatorTest {
    private final ResultCalculator calculator = new ResultCalculator();

    @Test
    void calculateCountsStrikes() {
        Result result = calculator.calculate(answer(4, 2, 5), GuessNumbers.from("123"));

        assertThat(result.getStrikes()).isEqualTo(1);
        assertThat(result.getBalls()).isZero();
    }

    @Test
    void calculateCountsBalls() {
        Result result = calculator.calculate(answer(4, 2, 5), GuessNumbers.from("456"));

        assertThat(result.getStrikes()).isEqualTo(1);
        assertThat(result.getBalls()).isEqualTo(1);
    }

    @Test
    void calculateCountsTwoBalls() {
        Result result = calculator.calculate(answer(4, 2, 5), GuessNumbers.from("214"));

        assertThat(result.getStrikes()).isZero();
        assertThat(result.getBalls()).isEqualTo(2);
    }

    @Test
    void calculateCountsThreeBalls() {
        Result result = calculator.calculate(answer(4, 2, 5), GuessNumbers.from("254"));

        assertThat(result.getStrikes()).isZero();
        assertThat(result.getBalls()).isEqualTo(3);
    }

    @Test
    void calculateCountsTwoStrikes() {
        Result result = calculator.calculate(answer(4, 2, 5), GuessNumbers.from("421"));

        assertThat(result.getStrikes()).isEqualTo(2);
        assertThat(result.getBalls()).isZero();
    }

    @Test
    void calculateCountsOneStrikeTwoBalls() {
        Result result = calculator.calculate(answer(4, 2, 5), GuessNumbers.from("452"));

        assertThat(result.getStrikes()).isEqualTo(1);
        assertThat(result.getBalls()).isEqualTo(2);
    }

    @Test
    void calculateReturnsNothing() {
        Result result = calculator.calculate(answer(4, 2, 5), GuessNumbers.from("789"));

        assertThat(result.isNothing()).isTrue();
        assertThat(result.getStrikes()).isZero();
        assertThat(result.getBalls()).isZero();
    }

    @Test
    void calculateDetectsThreeStrikes() {
        Result result = calculator.calculate(answer(7, 1, 3), GuessNumbers.from("713"));

        assertThat(result.isThreeStrikes()).isTrue();
        assertThat(result.getStrikes()).isEqualTo(3);
    }

    private ComputerNumbers answer(int first, int second, int third) {
        List<Integer> values = new ArrayList<>();
        values.add(first);
        values.add(second);
        values.add(third);
        return ComputerNumbers.generate(new FixedGenerator(values));
    }

    private static class FixedGenerator extends RandomNumberGenerator {
        private final List<Integer> numbers;

        private FixedGenerator(List<Integer> numbers) {
            this.numbers = numbers;
        }

        @Override
        public List<Integer> generate() {
            return new ArrayList<>(numbers);
        }
    }
}
