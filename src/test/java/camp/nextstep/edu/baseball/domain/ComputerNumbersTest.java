package camp.nextstep.edu.baseball.domain;

import camp.nextstep.edu.baseball.util.RandomNumberGenerator;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ComputerNumbersTest {

    @Test
    void generateReturnsThreeDistinctNumbersInRange() {
        ComputerNumbers numbers = ComputerNumbers.generate(new FixedGenerator(seedNumbers()));
        List<Integer> values = numbers.getNumbers();

        assertThat(values).hasSize(3);
        assertAllInRange(values);
        assertNoDuplicates(values);
    }

    @Test
    void getNumbersReturnsDefensiveCopy() {
        ComputerNumbers numbers = ComputerNumbers.generate(new FixedGenerator(seedNumbers()));

        List<Integer> first = numbers.getNumbers();
        first.set(0, 9);

        assertThat(numbers.getNumbers()).containsExactly(1, 2, 3);
    }

    private void assertAllInRange(List<Integer> values) {
        for (int value : values) {
            assertThat(value).isBetween(1, 9);
        }
    }

    private void assertNoDuplicates(List<Integer> values) {
        boolean[] used = new boolean[10];
        for (int value : values) {
            assertThat(used[value]).isFalse();
            used[value] = true;
        }
    }

    private List<Integer> seedNumbers() {
        List<Integer> seed = new ArrayList<>();
        seed.add(1);
        seed.add(2);
        seed.add(3);
        return seed;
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
