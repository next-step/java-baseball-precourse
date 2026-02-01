package baseball;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class ComputerTest {

    @Test
    @DisplayName("생성된 숫자는 3자리여야 하며, 1~9 사이의 중복 없는 수여야 한다")
    void computerGenerateRandomCase() {
        Computer computer = new Computer();

        List<Integer> numbers = computer.generateNumbers();

        assertThat(numbers).hasSize(3);

        for (Integer number : numbers) {
            assertThat(number).isBetween(1, 9);
        }

        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        assertThat(uniqueNumbers).hasSize(3);
    }
}
