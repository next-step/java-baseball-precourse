package view;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.*;

class InputViewTest {

    private InputView inputView;
    private final InputStream standardIn = System.in;

    @AfterEach
    void tearDown() {
        System.setIn(standardIn);
    }

    private void provideInput(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        inputView = new InputView();
    }

    @Test
    @DisplayName("정상적인 3자리 숫자를 입력하면 int 배열을 반환한다")
    void success_getUserNumbers() throws Exception {
        provideInput("123");

        int[] result = inputView.getUserNumbers();

        assertArrayEquals(new int[]{1, 2, 3}, result);
    }

    @ParameterizedTest
    @ValueSource(strings = {"12", "1234", "abc", "102", "112", ""})
    @DisplayName("잘못된 형식의 숫자를 입력하면 예외가 발생한다")
    void fail_getUserNumbers(String input) {
        provideInput(input);

        assertThrows(IllegalArgumentException.class, () -> {
            inputView.getUserNumbers();
        });
    }

    @Test
    @DisplayName("재시작 옵션으로 1을 입력하면 정수 1을 반환한다")
    void success_getResumeOption() throws Exception {
        provideInput("1");

        int result = inputView.getResumeOption();

        assertEquals(1, result);
    }

    @ParameterizedTest
    @ValueSource(strings = {"3", "0", "a", "11"})
    @DisplayName("재시작 옵션으로 1 또는 2가 아닌 값을 입력하면 예외가 발생한다")
    void fail_getResumeOption(String input) {
        provideInput(input);

        assertThrows(IllegalArgumentException.class, () -> {
            inputView.getResumeOption();
        });
    }
}