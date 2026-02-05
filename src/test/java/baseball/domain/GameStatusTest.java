package baseball.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class GameStatusTest {

    @Test
    @DisplayName("'1' 입력 시 RESTART 상태를 반환한다.")
    void fromWithOneShouldReturnRestart() {
        GameStatus status = GameStatus.from("1");

        assertThat(status).isEqualTo(GameStatus.RESTART);
    }

    @Test
    @DisplayName("'2' 입력 시 EXIT 상태를 반환한다.")
    void fromWithTwoShouldReturnExit() {
        GameStatus status = GameStatus.from("2");

        assertThat(status).isEqualTo(GameStatus.EXIT);
    }

    @ParameterizedTest
    @ValueSource(strings = {"3", "a", "12"})
    @DisplayName("'1' 또는 '2'가 아닌 입력 시 예외가 발생한다.")
    void fromWithInvalidInputShouldThrowException(String input) {
        assertThatThrownBy(() -> GameStatus.from(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 1 또는 2만 입력 가능합니다.");
    }

    @Test
    @DisplayName("RESTART 상태는 isRestart() 호출 시 true를 반환한다.")
    void isRestartForRestartStatusShouldReturnTrue() {
        GameStatus status = GameStatus.RESTART;

        assertThat(status.isRestart()).isTrue();
    }

    @Test
    @DisplayName("EXIT 상태는 isRestart() 호출 시 false를 반환한다.")
    void isRestartForExitStatusShouldReturnFalse() {
        GameStatus status = GameStatus.EXIT;

        assertThat(status.isRestart()).isFalse();
    }
}
