package baseball;

import static org.assertj.core.api.Assertions.assertThat;

import baseball.model.BaseballNumbers;
import baseball.model.GameResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;

public class BaseballModelTest {

    @Test
    @DisplayName("숫자와 위치가 같으면 '스트라이크'로 판정된다")
    void compare_StrikeTest() {
        BaseballNumbers computer = new BaseballNumbers(List.of(1, 2, 3));
        BaseballNumbers player = new BaseballNumbers(List.of(1, 2, 5));

        // When: 비교 로직을 실행하면
        GameResult result = computer.compare(player);

        // Then: 2스트라이크여야 한다
        assertThat(result.getStrikes()).isEqualTo(2);
    }

    @Test
    @DisplayName("숫자는 같지만 위치가 다르면 '볼'로 판정된다")
    void compare_BallTest() {
        BaseballNumbers computer = new BaseballNumbers(List.of(1, 2, 3));
        BaseballNumbers player = new BaseballNumbers(List.of(3, 1, 2));

        // When: 비교 로직을 실행하면
        GameResult result = computer.compare(player);

        // Then: 3볼 0스트라이크여야 한다
        assertThat(result.getBalls()).isEqualTo(3);
    }
}
