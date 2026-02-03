package com.dto;

/**
 * 야구 게임의 3 자리 숫자
 */
public record Number(int first, int second, int third) {

    /**
     * 제공한 {@code number} 가 포함되어 있는지 여부
     */
    public boolean contains(int number) {
        return number == first || number == second || number == third;
    }
}
