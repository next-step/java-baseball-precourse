package model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class RefereeTest {

    private Referee referee;
    private final int[] computerNumbers = {1, 2, 3};

    @BeforeEach
    void setUp() {
        referee = new Referee();
    }

    @ParameterizedTest
    @CsvSource({
            "1, 2, 3, 0, 3",
            "3, 1, 2, 3, 0",
            "1, 3, 2, 2, 1",
            "1, 4, 5, 0, 1",
            "4, 5, 6, 0, 0",
            "2, 3, 1, 3, 0"
    })
    @DisplayName("사용자 입력에 따른 볼과 스트라이크 개수를 정확히 계산해야 한다")
    void testJudgeGameScore(int n1, int n2, int n3, int expectedBall, int expectedStrike) {
        int[] userNumbers = {n1, n2, n3};

        int[] score = referee.judgeGameScore(userNumbers, computerNumbers);

        assertAll(
                () -> assertEquals(expectedBall, score[0], "볼 개수가 일치하지 않습니다."),
                () -> assertEquals(expectedStrike, score[1], "스트라이크 개수가 일치하지 않습니다.")
        );
    }

    @Test
    @DisplayName("3스트라이크일 경우 게임 종료 판정(true)을 내려야 한다")
    void testJudgeGameOver_True() {
        int[] score = {0, 3};

        assertTrue(referee.judgeGameOver(score));
    }

    @Test
    @DisplayName("3스트라이크가 아닐 경우 게임 종료 판정(false)을 내려야 한다")
    void testJudgeGameOver_False() {
        int[] score = {2, 1};

        assertFalse(referee.judgeGameOver(score));
    }
}