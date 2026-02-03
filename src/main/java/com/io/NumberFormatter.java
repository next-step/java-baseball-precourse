package com.io;

import com.dto.Number;
import com.exception.InvalidFormatException;

/**
 * 콘솔 입력을 {@link Number} 로 format 해주는 클래스
 */
public class NumberFormatter implements Formatter<Number> {

    private static final char ZERO = '0';

    @Override
    public Number format(String input) throws InvalidFormatException {
        if (
                input == null ||
                (input = input.trim()).length() != 3
        ) {
            throw new InvalidFormatException("Invalid input");
        }

        int first, second, third;

        // input 에서 각 자리 숫자를 가져온다.
        first = parseNumberOnIndex(input, 0);
        second = parseNumberOnIndex(input, 1);
        third = parseNumberOnIndex(input, 2);

        // 3 숫자는 서로 다른 숫자여야 한다.
        if (first == second || second == third || first == third) {
            throw new InvalidFormatException("Invalid input");
        }

        return new Number(first, second, third);
    }

    private int parseNumberOnIndex(String str, int index) {
        if (str.length() <= index) {
            throw new InvalidFormatException("Invalid number format index");
        }

        char c = str.charAt(index);

        if (!Character.isDigit(c)) {
            throw new InvalidFormatException("Not a number");
        }

        if (c <= ZERO) {
            throw new InvalidFormatException("Only 1 - 9 digits available");
        }

        return c - ZERO;
    }
}
