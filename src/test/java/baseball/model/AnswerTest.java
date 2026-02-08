package baseball.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class AnswerTest {

    @DisplayName("정답과 입력을 비교하여 스트라이크와 볼 개수를 계산한다.")
    @ParameterizedTest(name = "정답 : {0}, 입력 : {1} -> {2}스트라이크 {3}볼")
    @CsvSource({
            "123, 123, 3, 0",
            "123, 124, 2, 0",
            "123, 132, 1, 2",
            "123, 312, 0, 3",
            "123, 456, 0, 0",
            "123, 321, 1, 2",
            "713, 123, 1, 1",
            "713, 671, 0, 2"
    })
    void compare(String answerStr, String guessStr, int expectedStrikes, int expectedBalls) {
        BaseballNumber answerNumber = BaseballNumber.fromString(answerStr);
        Answer answer = Answer.from(answerNumber);
        BaseballNumber guessNumber = BaseballNumber.fromString(guessStr);

        Score score = answer.compare(guessNumber);

        assertThat(score.getStrikes()).isEqualTo(expectedStrikes);
        assertThat(score.getBalls()).isEqualTo(expectedBalls);
    }
}
