package baseball.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PlayerTest {

    @Test
    @DisplayName("플레이어는 3자리의 유효한 숫자로 생성된다.")
    void createPlayerSuccess() {
        String input = "123";

        Player player = new Player(input);
        List<Integer> numbers = player.getNumbers();

        assertThat(numbers).containsExactly(1, 2, 3);
    }

    @ParameterizedTest
    @ValueSource(strings = {"12", "1234", "abc"})
    @DisplayName("플레이어 생성 시 3자리의 1-9 숫자가 아니면 예외가 발생한다.")
    void createPlayerWithInvalidFormatShouldThrowException(String input) {
        assertThatThrownBy(() -> new Player(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 1-9 사이의 숫자 3개를 입력해야 합니다.");
    }

    @Test
    @DisplayName("플레이어 생성 시 중복된 숫자가 있으면 예외가 발생한다.")
    void createPlayerWithDuplicateNumbersShouldThrowException() {
        String input = "112";

        assertThatThrownBy(() -> new Player(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 중복된 숫자가 있습니다.");
    }

    @Test
    @DisplayName("플레이어 생성 시 0이 포함되어 있으면 예외가 발생한다.")
    void createPlayerWithZeroShouldThrowException() {
        String input = "102";

        assertThatThrownBy(() -> new Player(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 1-9 사이의 숫자 3개를 입력해야 합니다.");
    }
}
