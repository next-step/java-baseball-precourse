package com.io;

import java.io.BufferedReader;

/**
 * 야구 게임을 완료했을 때 재시작 입력을 받아 {@code Boolean} 으로 format 해 제공하는 클래스
 */
public class YesOrNoReceiver extends AbstractInputReceiver<Boolean> {

    public YesOrNoReceiver(BufferedReader br, YesOrNoFormatter yesOrNoFormatter) {
        super(br, yesOrNoFormatter);
    }
}
