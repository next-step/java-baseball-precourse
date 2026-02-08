package camp.nextstep.edu.baseball.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RestartValidatorTest {
    private final RestartValidator validator = new RestartValidator();

    @Test
    void validateRestartAcceptsOneOrTwo() {
        assertThatCode(() -> validator.validateRestart("1"))
                .doesNotThrowAnyException();
        assertThatCode(() -> validator.validateRestart("2"))
                .doesNotThrowAnyException();
    }

    @Test
    void validateRestartRejectsOtherValues() {
        assertInvalidRestart("3");
    }

    @Test
    void validateRestartRejectsInvalidForms() {
        assertInvalidRestart("0");
        assertInvalidRestart("11");
        assertInvalidRestart("a");
        assertInvalidRestart("");
        assertInvalidRestart(null);
    }

    private void assertInvalidRestart(String input) {
        assertThatThrownBy(() -> validator.validateRestart(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }
}
