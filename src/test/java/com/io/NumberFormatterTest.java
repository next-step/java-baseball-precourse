package com.io;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.dto.Number;
import com.exception.InvalidFormatException;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class NumberFormatterTest {

    private static final NumberFormatter formater = new NumberFormatter();

    private static Stream<Arguments> validArguments() {
        return Stream.of(
                Arguments.of("123", new Number(1, 2, 3)),
                Arguments.of("321", new Number(3, 2, 1)),
                Arguments.of("456", new Number(4, 5, 6)),
                Arguments.of("654", new Number(6, 5, 4)),
                Arguments.of("789", new Number(7, 8, 9)),
                Arguments.of("987", new Number(9, 8, 7))
        );
    }

    private static Stream<Arguments> invalidArguments() {
        return Stream.of(
                Arguments.of("012"),
                Arguments.of("102"),
                Arguments.of("120"),
                Arguments.of("121"),
                Arguments.of("122"),
                Arguments.of("221"),
                Arguments.of("222"),
                Arguments.of("a12"),
                Arguments.of("1 2"),
                Arguments.of("12."),
                Arguments.of("abc"),
                Arguments.of("1"),
                Arguments.of("12"),
                Arguments.of(""),
                Arguments.of("     "),
                Arguments.of((Object) null)
        );
    }

    @ParameterizedTest
    @MethodSource("validArguments")
    @DisplayName("숫자 형식의 입력을 format 할 수 있다.")
    void format(String input, Number expected) {
        Number result = formater.format(input);

        assertThat(result).isNotNull()
                .hasNoNullFieldsOrProperties()
                .isEqualTo(expected);
    }

    @ParameterizedTest
    @MethodSource("invalidArguments")
    @DisplayName("올바르지 않은 입력은 InvalidFormatException 에러를 일으킨다.")
    void testInvalidFormatException(String input) {

        assertThatThrownBy(() -> formater.format(input))
                .isInstanceOf(InvalidFormatException.class);
    }
}