package baseball.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class GameTest {

    @Test
    void correctGuess_finishesGame() {
        // given
        AnswerGenerator generator = new FixedAnswerGenerator("425");
        Game game = new Game(generator);

        // when
        Judgement judgement = game.guess(BaseballNumber.from("425"));

        // then
        assertThat(game.isFinished()).isTrue();
        assertThat(judgement.getStrike()).isEqualTo(GameRule.DIGIT_COUNT);
        assertThat(judgement.getBall()).isEqualTo(0);
    }

    @Test
    void wrongGuess_doesNotFinishGame() {
        // given
        AnswerGenerator generator = new FixedAnswerGenerator("425");
        Game game = new Game(generator);

        // when
        Judgement judgement = game.guess(BaseballNumber.from("123"));

        // then
        assertThat(game.isFinished()).isFalse();
        assertThat(judgement.getStrike()).isNotEqualTo(GameRule.DIGIT_COUNT);
    }


    // 고정된 답안을 생성하는 AnswerGenerator 구현체
    private static class FixedAnswerGenerator implements AnswerGenerator {
        private final String answer;

        private FixedAnswerGenerator(String answer) {
            this.answer = answer;
        }

        @Override
        public BaseballNumber generate() {
            return BaseballNumber.from(answer);
        }
    }
}
