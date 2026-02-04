package baseball.model;

import baseball.exception.InvalidInputException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class BaseballNumberTest {

    // 정상 입력 테스트
    @Test
    @DisplayName("정상 입력이면 BaseballNumber 객체를 생성한다.")
    void from_validInput_success() {
        // given
        String input = "123";

        // when
        BaseballNumber baseballNumber = BaseballNumber.from(input);

        // then
        assertThat(baseballNumber.getDigits()).isEqualTo(Arrays.asList(1, 2, 3));
    }

    // 비정상 입력 테스트
    @Test
    @DisplayName("Null 또는 빈 문자열 입력 시 InvalidInputException을 던진다.")
    void from_nullOrEmptyInput_throwsException() {
        assertThatThrownBy(() -> BaseballNumber.from(null))
            .isInstanceOf(InvalidInputException.class);
        assertThatThrownBy(() -> BaseballNumber.from(""))
            .isInstanceOf(InvalidInputException.class);
    }

    @Test
    @DisplayName("자리수가 올바르지 않은 입력 시 InvalidInputException을 던진다.")
    void from_invalidLengthInput_throwsException() {
        assertThatThrownBy(() -> BaseballNumber.from("12"))
            .isInstanceOf(InvalidInputException.class);
        assertThatThrownBy(() -> BaseballNumber.from("1234"))
            .isInstanceOf(InvalidInputException.class);
    }

    @Test
    @DisplayName("숫자가 아닌 문자가 포함된 입력 시 InvalidInputException을 던진다.")
    void from_nonDigitInput_throwsException() {
        assertThatThrownBy(() -> BaseballNumber.from("12a"))
            .isInstanceOf(InvalidInputException.class);
        assertThatThrownBy(() -> BaseballNumber.from("1 2"))
            .isInstanceOf(InvalidInputException.class);
        assertThatThrownBy(() -> BaseballNumber.from("1-2"))
            .isInstanceOf(InvalidInputException.class);
    }

    @Test
    @DisplayName("중복된 숫자가 포함된 입력 시 InvalidInputException을 던진다.")
    void from_duplicateDigitsInput_throwsException() {
        assertThatThrownBy(() -> BaseballNumber.from("112"))
            .isInstanceOf(InvalidInputException.class);
        assertThatThrownBy(() -> BaseballNumber.from("121"))
            .isInstanceOf(InvalidInputException.class);
        assertThatThrownBy(() -> BaseballNumber.from("211"))
            .isInstanceOf(InvalidInputException.class);
        assertThatThrownBy(() -> BaseballNumber.from("999"))
            .isInstanceOf(InvalidInputException.class);
    }
}
