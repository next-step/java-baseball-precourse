package com.io;

import com.dto.Number;
import java.io.BufferedReader;

/**
 * 야구 게임 숫자를 입력 받아 {@link Number} 로 format 해 제공하는 클래스
 */
public class NumberReceiver extends AbstractInputReceiver<Number> {

    public NumberReceiver(BufferedReader br, NumberFormatter numberFormatter) {
        super(br, numberFormatter);
    }
}
