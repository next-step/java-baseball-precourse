package baseball.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ScoreTest {

    @DisplayName("3스트라이크면 정답")
    @Test
    void isAllStrike() {
        Score score = Score.of(3, 0, 3);
        assertThat(score.isAllStrike()).isTrue();
    }

    @DisplayName("3스트라이크가 아니면 오답")
    @Test
    void isNotAllStrike() {
        Score score = Score.of(2, 0, 3);
        assertThat(score.isAllStrike()).isFalse();
    }

    @DisplayName("스트라이크와 볼이 모두 0이면 낫싱이다.")
    @Test
    void isNothing() {
        Score score = Score.of(0, 0, 3);
        assertThat(score.isNothing()).isTrue();
    }

    @DisplayName("스트라이크나 볼이 있으면 낫싱이 아니다.")
    @Test
    void isNotNothing() {
        assertThat(Score.of(1, 0, 3).isNothing()).isFalse();
        assertThat(Score.of(0, 1, 3).isNothing()).isFalse();
    }

    @DisplayName("음수 값으로 생성하면 예외가 발생한다.")
    @Test
    void create_negative() {
        assertThatThrownBy(() -> Score.of(-1, 0, 3))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
