package baseball.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ComputerTest {

    @RepeatedTest(100)
    @DisplayName("컴퓨터는 3자리의 중복되지 않는 숫자를 생성한다.")
    void createComputerShouldGenerateThreeUniqueNumbers() {

        Computer computer = new Computer();
        List<Integer> numbers = computer.getNumbers();

        assertThat(numbers).hasSize(3);
        assertThat(numbers).doesNotHaveDuplicates();
    }
}
