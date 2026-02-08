package baseball.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BaseballNumberTest {

    @DisplayName("3자리 숫자로 생성할 수 있다.")
    @ParameterizedTest
    @ValueSource(strings = {"123", "456", "789", "159"})
    void create_valid(String input) {
        BaseballNumber number = BaseballNumber.fromString(input);
        assertThat(number).isNotNull();
        assertThat(number.size()).isEqualTo(3);
    }

    @DisplayName("3자리가 아니면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"12", "1234", ""})
    void create_invalid_length(String input) {
        assertThatThrownBy(() -> BaseballNumber.fromString(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("숫자가 아닌 문자가 포함되면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"12a", "abc", "1-3"})
    void create_non_numeric(String input) {
        assertThatThrownBy(() -> BaseballNumber.fromString(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("0이 포함되면 예외가 발생한다.")
    @Test
    void create_with_zero() {
        assertThatThrownBy(() -> BaseballNumber.fromString("102"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("중복된 숫자가 있으면 예외가 발생한다.")
    @ParameterizedTest
    @ValueSource(strings = {"112", "121", "333"})
    void create_duplicate(String input) {
        assertThatThrownBy(() -> BaseballNumber.fromString(input))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("랜덤 생성된 숫자는 유효해야 한다.")
    @Test
    void random_valid() {
        BaseballNumber number = BaseballNumber.random();
        assertThat(number).isNotNull();
        assertThat(number.size()).isEqualTo(3);
    }
}
