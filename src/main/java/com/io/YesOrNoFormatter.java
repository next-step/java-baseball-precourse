package com.io;

import com.exception.InvalidFormatException;

/**
 * 콘솔 입력을 {@code true(yes)} or {@code false(no)} 로 format 해 제공하는 클래스
 */
public class YesOrNoFormatter implements Formatter<Boolean> {

    @Override
    public Boolean format(String input) throws InvalidFormatException {
        boolean result = false;

        if (input != null && !input.isEmpty()) {

            // 확실히 yes 인 것들만 추려낸다.
            if (
                    input.equals("Y") ||
                    input.equals("YES") ||
                    input.equals("y") ||
                    input.equals("yes")
            ) {
                result = true;
            }
        }

        return result;
    }
}
