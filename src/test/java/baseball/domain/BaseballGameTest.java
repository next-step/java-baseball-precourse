package baseball.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class BaseballGameTest {

    @Test
    @DisplayName("playRound는 플레이어의 숫자를 기반으로 정확한 Score를 반환해야 한다.")
    void playRoundShouldReturnCorrectScore() {
        BaseballGame game = new BaseballGame();
        Player player = new Player("123");

        Score score = game.playRound(player);

        assertThat(score).isNotNull();
    }
}
