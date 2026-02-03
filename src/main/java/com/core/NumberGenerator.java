package com.core;

import com.dto.Number;
import java.util.Random;

/**
 * 무작위 {@link Number} 생성해주는 클래스
 */
public class NumberGenerator {

    private final Random rand;
    private final int lowerBoundInclusive, upperBoundExclusive;

    /**
     * @param lowerBoundInclusive {@code bound <= (생성되는 수)}
     * @param upperBoundExclusive {@code (생성되는 수) < bound}
     */
    public NumberGenerator(Random rand, int lowerBoundInclusive, int upperBoundExclusive) {
        this.rand = rand;
        this.lowerBoundInclusive = lowerBoundInclusive;
        this.upperBoundExclusive = upperBoundExclusive;

        if (lowerBoundInclusive >= upperBoundExclusive) {
            throw new IllegalArgumentException("Lower bound must less than upper bound");
        }
    }

    /**
     * 랜덤한 {@link Number} 를 생성해 제공한다.
     */
    public Number getRandomNumber() {
        boolean[] recordTable = new boolean[upperBoundExclusive - lowerBoundInclusive];

        int first = getRandomNumberExcept(recordTable);
        int second = getRandomNumberExcept(recordTable);
        int third = getRandomNumberExcept(recordTable);

        return new Number(first, second, third);
    }

    private int getRandomNumberExcept(boolean[] numberTable) {
        while (true) {
            int randNum = rand.nextInt(lowerBoundInclusive, upperBoundExclusive);
            int i = randNum - lowerBoundInclusive;

            if (!numberTable[i]) {
                numberTable[i] = true;
                return randNum;
            }
        }
    }
}
