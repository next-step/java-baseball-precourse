package com.io;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class YesOrNoFormatterTest {

    private static final YesOrNoFormatter formatter = new YesOrNoFormatter();

    private static Stream<Arguments> yesArguments() {
        return Stream.of(
                Arguments.of("yes"),
                Arguments.of("y"),
                Arguments.of("YES"),
                Arguments.of("Y")
        );
    }

    private static Stream<Arguments> noArguments() {
        return Stream.of(
                Arguments.of("no"),
                Arguments.of("n"),
                Arguments.of("this is invalid"),
                Arguments.of("i am Groot"),
                Arguments.of(""),
                Arguments.of("     "),
                Arguments.of((Object) null)
        );
    }

    @ParameterizedTest
    @MethodSource("yesArguments")
    @DisplayName("Yes 입력을 format 할 수 있다.")
    void format(String input) {

        Boolean result = formatter.format(input);

        assertThat(result).isNotNull().isTrue();
    }

    @ParameterizedTest
    @MethodSource("noArguments")
    @DisplayName("정확히 YES 가 아닌 모든 입력은 false 로 format 된다.")
    void testNoFormats(String input) {

        Boolean result = formatter.format(input);

        assertThat(result).isNotNull().isFalse();
    }
}
