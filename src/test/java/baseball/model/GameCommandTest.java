package baseball.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class GameCommandTest {

    @DisplayName("1을 입력하면 재시작(RESTART) 반환")
    @Test
    void restart() {
        GameCommand command = GameCommand.from("1");
        assertThat(command).isEqualTo(GameCommand.RESTART);
    }

    @DisplayName("2를 입력하면 종료(EXIT) 반환")
    @Test
    void exit() {
        GameCommand command = GameCommand.from("2");
        assertThat(command).isEqualTo(GameCommand.EXIT);
    }

    @DisplayName("공백이 있으면 삭제 후 처리")
    @Test
    void trim() {
        assertThat(GameCommand.from(" 1 ")).isEqualTo(GameCommand.RESTART);
    }

    @DisplayName("유효하지 않은 입력은 예외 발생")
    @ParameterizedTest
    @ValueSource(strings = {"3", "a", "", "0"})
    void invalid(String input) {
        assertThatThrownBy(() -> GameCommand.from(input))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
