package baseball;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class JudgeTest {

    private final Judge judge = new Judge();

    @Test
    @DisplayName("3스트라이크: 위치와 숫자가 모두 같으면 3스트라이크 반환")
    void judge3StrikeCase() {
        List<Integer> computer = List.of(1, 2, 3);
        List<Integer> user = List.of(1, 2, 3);

        String result = judge.compare(computer, user);

        assertThat(result).isEqualTo("3스트라이크");
    }

    @Test
    @DisplayName("낫싱: 겹치는 숫자가 하나도 없으면 낫싱 반환")
    void judgeNothingCase() {
        List<Integer> computer = List.of(1, 2, 3);
        List<Integer> user = List.of(4, 5, 6);

        String result = judge.compare(computer, user);

        assertThat(result).isEqualTo("낫싱");
    }

    @Test
    @DisplayName("1볼 1스트라이크: 1개는 위치 같음, 1개는 위치 다름")
    void judge1Ball1StrikeCase() {
        List<Integer> computer = List.of(1, 2, 3);
        List<Integer> user = List.of(1, 3, 4);

        String result = judge.compare(computer, user);

        assertThat(result).isEqualTo("1볼 1스트라이크");
    }

    @Test
    @DisplayName("2볼: 2개의 숫자가 값은 같으나 위치가 다름")
    void judge2BallCase() {
        List<Integer> computer = List.of(1, 2, 3);
        List<Integer> user = List.of(2, 1, 5);

        String result = judge.compare(computer, user);

        assertThat(result).isEqualTo("2볼");
    }
}
