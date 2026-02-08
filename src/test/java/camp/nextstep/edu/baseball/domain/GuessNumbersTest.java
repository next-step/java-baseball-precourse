package camp.nextstep.edu.baseball.domain;

import java.util.List;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class GuessNumbersTest {

    @Test
    void fromParsesDigitsToNumbers() {
        GuessNumbers guess = GuessNumbers.from("123");

        List<Integer> values = guess.getNumbers();
        assertThat(values).containsExactly(1, 2, 3);
    }

    @Test
    void getNumbersReturnsDefensiveCopy() {
        GuessNumbers guess = GuessNumbers.from("123");

        List<Integer> first = guess.getNumbers();
        first.set(0, 9);

        assertThat(guess.getNumbers()).containsExactly(1, 2, 3);
    }

    @Test
    void fromRejectsNull() {
        assertInvalidInput(null);
    }

    @Test
    void fromRejectsEmpty() {
        assertInvalidInput("");
    }

    @Test
    void fromRejectsWrongLength() {
        assertInvalidInput("12");
    }

    @Test
    void fromRejectsNonDigit() {
        assertInvalidInput("12a");
    }

    @Test
    void fromRejectsZero() {
        assertInvalidInput("102");
    }

    @Test
    void fromRejectsDuplicate() {
        assertInvalidInput("112");
    }

    private void assertInvalidInput(String input) {
        assertThatThrownBy(() -> GuessNumbers.from(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }
}
