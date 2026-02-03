package com.io;

import com.exception.InvalidFormatException;

/**
 * 평문 문자열 {@code (input)} 을 원하는 형태로 format 하는 방법에 대한 계약
 *
 * @param <T> format 되길 원하는 형태
 */
public interface Formatter<T> {

    /**
     * new line input 으로부터 원하는 {@code T} 로 format 하는 메서드
     * <p>
     * Format 안맞으면 그냥 Ex throw 하거나 {@code null} return
     *
     * @param input {@code br.readLine()} 으로 받은 new line
     * @throws InvalidFormatException {@code input} 으로부터 {@code T} 를 만들 수 없을 때
     */
    T format(String input) throws InvalidFormatException;
}
