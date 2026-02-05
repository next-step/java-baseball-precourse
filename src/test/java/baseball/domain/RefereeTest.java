package baseball.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RefereeTest {

    @Test
    @DisplayName("3스트라이크를 정확히 판정한다.")
    void compare3Strikes() {
        List<Integer> computer = List.of(1, 2, 3);
        List<Integer> player = List.of(1, 2, 3);

        Score score = Referee.compare(computer, player);

        assertThat(score.getStrike()).isEqualTo(3);
        assertThat(score.toString()).isEqualTo("3스트라이크");
    }

    @Test
    @DisplayName("1스트라이크 2볼을 정확히 판정한다.")
    void compare1Strike2Balls() {
        List<Integer> computer = List.of(1, 2, 3);
        List<Integer> player = List.of(1, 3, 2);

        Score score = Referee.compare(computer, player);

        assertThat(score.getStrike()).isEqualTo(1);
        assertThat(score.toString()).isEqualTo("2볼 1스트라이크");
    }

    @Test
    @DisplayName("3볼을 정확히 판정한다.")
    void compare3Balls() {
        List<Integer> computer = List.of(1, 2, 3);
        List<Integer> player = List.of(3, 1, 2);

        Score score = Referee.compare(computer, player);

        assertThat(score.getStrike()).isEqualTo(0);
        assertThat(score.toString()).isEqualTo("3볼");
    }

    @Test
    @DisplayName("낫싱을 정확히 판정한다.")
    void compareNothing() {
        List<Integer> computer = List.of(1, 2, 3);
        List<Integer> player = List.of(4, 5, 6);

        Score score = Referee.compare(computer, player);

        assertThat(score.getStrike()).isEqualTo(0);
        assertThat(score.toString()).isEqualTo("낫싱");
    }
    
    @Test
    @DisplayName("1스트라이크를 정확히 판정한다.")
    void compare1Strike() {
        List<Integer> computer = List.of(1, 2, 3);
        List<Integer> player = List.of(1, 4, 5);

        Score score = Referee.compare(computer, player);

        assertThat(score.getStrike()).isEqualTo(1);
        assertThat(score.toString()).isEqualTo("1스트라이크");
    }

    @Test
    @DisplayName("1볼을 정확히 판정한다.")
    void compare1Ball() {
        List<Integer> computer = List.of(1, 2, 3);
        List<Integer> player = List.of(4, 1, 5);

        Score score = Referee.compare(computer, player);

        assertThat(score.getStrike()).isEqualTo(0);
        assertThat(score.toString()).isEqualTo("1볼");
    }
}
