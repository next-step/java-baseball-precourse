package com.core;

import com.dto.Number;
import com.dto.Score;

/**
 * 두 {@link Number} 로 야구 게임 결과를 계산하는 클래스
 */
public class Calculator {

    /**
     * 컴퓨터, 유저 숫자를 비교해 결과를 계산해 제공한다.
     *
     * @param gameNumber 컴퓨터 숫자
     * @param userNumber 유저 숫자
     */
    public Score calcScore(Number gameNumber, Number userNumber) {
        int numOfStrikes = this.calcNumOfStrikes(gameNumber, userNumber);
        int numOfBalls = this.calcNumOfBalls(gameNumber, userNumber);
        return new Score(numOfStrikes, numOfBalls);
    }

    private int calcNumOfStrikes(Number gameNumber, Number userNumber) {
        int cnt = 0;

        if (gameNumber.first() == userNumber.first()) {
            cnt++;
        }

        if (gameNumber.second() == userNumber.second()) {
            cnt++;
        }

        if (gameNumber.third() == userNumber.third()) {
            cnt++;
        }

        return cnt;
    }

    private int calcNumOfBalls(Number gameNumber, Number userNumber) {
        int cnt = 0;
        int userNumFirst = userNumber.first();
        int userNumSecond = userNumber.second();
        int userNumThird = userNumber.third();

        if (gameNumber.first() != userNumFirst && gameNumber.contains(userNumFirst)) {
            cnt++;
        }

        if (gameNumber.second() != userNumSecond && gameNumber.contains(userNumSecond)) {
            cnt++;
        }

        if (gameNumber.third() != userNumThird && gameNumber.contains(userNumThird)) {
            cnt++;
        }

        return cnt;
    }
}
