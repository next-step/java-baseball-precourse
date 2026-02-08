package camp.nextstep.edu.baseball.util;

import java.util.List;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RandomNumberGeneratorTest {

    @Test
    void generateReturnsThreeDistinctNumbersInRange() {
        RandomNumberGenerator generator = new RandomNumberGenerator();

        List<Integer> values = generator.generate();

        assertThat(values).hasSize(3);
        assertAllInRange(values);
        assertNoDuplicates(values);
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
}
