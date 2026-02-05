package baseball.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ScoreTest {

    @Test
    @DisplayName("스트라이크와 볼이 모두 있을 때, 'n볼 m스트라이크' 형식으로 반환한다.")
    void toStringWithStrikesAndBalls() {
        Score score = new Score(1, 2);

        String result = score.toString();

        assertThat(result).isEqualTo("2볼 1스트라이크");
    }

    @Test
    @DisplayName("스트라이크만 있을 때, 'n스트라이크' 형식으로 반환한다.")
    void toStringWithOnlyStrikes() {
        Score score = new Score(2, 0);

        String result = score.toString();

        assertThat(result).isEqualTo("2스트라이크");
    }

    @Test
    @DisplayName("볼만 있을 때, 'n볼' 형식으로 반환한다.")
    void toStringWithOnlyBalls() {
        Score score = new Score(0, 2);

        String result = score.toString();

        assertThat(result).isEqualTo("2볼");
    }

    @Test
    @DisplayName("스트라이크와 볼이 모두 없을 때, '낫싱'을 반환한다.")
    void toStringWithNothing() {
        Score score = new Score(0, 0);

        String result = score.toString();

        assertThat(result).isEqualTo("낫싱");
    }

    @Test
    @DisplayName("3스트라이크일 때 isFinished는 true를 반환한다.")
    void isFinishedWhen3StrikesShouldReturnTrue() {
        Score score = new Score(3, 0);

        boolean finished = score.isFinished();

        assertThat(finished).isTrue();
    }

    @Test
    @DisplayName("3스트라이크가 아닐 때 isFinished는 false를 반환한다.")
    void isFinishedWhenNot3StrikesShouldReturnFalse() {
        Score score = new Score(2, 1);

        boolean finished = score.isFinished();

        assertThat(finished).isFalse();
    }
}
