package com.dto;

/**
 * 한 야구 게임 제출에 대한 결과
 */
public record Score(int numOfStrikes, int numOfBalls) {

    public Score {
        if (
                numOfStrikes < 0 || numOfStrikes > 3
        ) {
            throw new IllegalArgumentException("Strikes must be [0, 3] range");
        }

        if (
                numOfBalls < 0 || numOfBalls > 3
        ) {
            throw new IllegalArgumentException("Balls must be [0, 3] range");
        }
    }

    /**
     * {@code 0 점} 인지에 대한 여부
     */
    public boolean isNothing() {
        return numOfStrikes + numOfBalls == 0;
    }

    /**
     * {@code 만점} 인지에 대한 여부
     */
    public boolean isPerfect() {
        return numOfStrikes == 3;
    }
}
