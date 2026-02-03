package com.core;

import static org.assertj.core.api.Assertions.assertThat;

import com.dto.Number;
import com.io.NumberFormatter;
import com.io.NumberReceiver;
import com.io.Printer;
import com.io.YesOrNoFormatter;
import com.io.YesOrNoReceiver;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class GameTest {

    private static final MockedPrinter mockedPrinter;
    private static final MockedBufferedReader mockedBufferedReader;

    private static final NumberFormatter numberFormatter;
    private static final NumberReceiver numberReceiver;
    private static final YesOrNoFormatter yesOrNoFormatter;
    private static final YesOrNoReceiver yesOrNoReceiver;

    private static final Calculator calculator;

    static {
        mockedPrinter = new MockedPrinter();
        mockedBufferedReader = new MockedBufferedReader();

        numberFormatter = new NumberFormatter();
        yesOrNoFormatter = new YesOrNoFormatter();

        numberReceiver = new NumberReceiver(
                mockedBufferedReader, numberFormatter
        );
        yesOrNoReceiver = new YesOrNoReceiver(
                mockedBufferedReader, yesOrNoFormatter
        );

        calculator = new Calculator();
    }

    @AfterEach
    void tearDown() {
        mockedPrinter.initCallCnt();
        mockedBufferedReader
                .initResponses()
                .initMethodCallCnt();
    }

    @Test
    @DisplayName("올바른 숫자 입력이 제공될때까지 입력을 게속 받는다.")
    void testNumberInput() {
        List<String> invalidInputs = Arrays.asList(
                "", "   ",
                "1   ", "  1", "  1  ", "a", "0", "1", "?", "/",
                "10", "11", "1a", "a1", "1 ",
                "120", "121", "1 3", "1a3"
        );
        String validInput = "123";

        // input 을 setup 해둔다.
        mockedBufferedReader
                .addResponses(invalidInputs)
                .addResponse(validInput);

        int invalidInputTestSize = invalidInputs.size();
        int testSize = invalidInputTestSize + 1;

        // game 만들어서 number input 을 넣어본다.
        Game game = this.createGame();
        game.queryNumberInputAndReceive();

        // 예상대로 돌아갔는지 검증한다.
        assertThat(mockedPrinter.getPrintInvalidNumberInputCallCnt())
                .isEqualTo(invalidInputTestSize);
        assertThat(mockedPrinter.getPrintNumberInputQueryCallCnt())
                .isEqualTo(testSize);

        assertThat(mockedBufferedReader.getMethodCallCnt())
                .isEqualTo(testSize);
    }

    @Test
    @DisplayName("확실히 Yes 가 아닌 입력들은 모두 No 로 처리된다.")
    void testYesOrNoInput() {
        List<String> noInputs = Arrays.asList(
                "", "   ",
                "1   ", "  1", "  1  ", "a", "0", "1", "?", "/",
                "10", "11", "1a", "a1", "1 ",
                "120", "121", "1 3", "1a3"
        );
        List<String> yesInputs = Arrays.asList(
                "y", "yes", "Y", "YES"
        );

        // input 을 setup 해둔다.
        mockedBufferedReader
                .addResponses(noInputs)
                .addResponses(yesInputs);

        int noInputTestSize = noInputs.size();
        int yesInputTestSize = yesInputs.size();

        // game 만들어서
        Game game = this.createGame();

        // yes or no input 을 넣어 결과를 검증한다.
        for (int i = 0; i < noInputTestSize; i++) {
            assertThat(game.queryRetryYesOrNoAndReceive()).isFalse();
        }

        for (int i = 0; i < yesInputTestSize; i++) {
            assertThat(game.queryRetryYesOrNoAndReceive()).isTrue();
        }
    }

    Game createGame() {
        return new Game(
                new Number(1, 2, 3),
                mockedPrinter, numberReceiver, yesOrNoReceiver,
                calculator
        );
    }
}

class MockedPrinter extends Printer {

    private int
            printNumberInputQueryCallCnt,
            printInvalidNumberInputCallCnt;

    @Override
    public void printNumberInputQuery() {
        printNumberInputQueryCallCnt++;
    }

    @Override
    public void printInvalidNumberInput() {
        printInvalidNumberInputCallCnt++;
    }

    @Override
    public void printGameRetryQuery() {
        // ignore
    }

    public int getPrintNumberInputQueryCallCnt() {
        return printNumberInputQueryCallCnt;
    }

    public int getPrintInvalidNumberInputCallCnt() {
        return printInvalidNumberInputCallCnt;
    }

    public void initCallCnt() {
        printInvalidNumberInputCallCnt = 0;
    }
}

@SuppressWarnings("UnusedReturnValue")
class MockedBufferedReader extends BufferedReader {

    private final Queue<String> responseList;
    private int methodCallCnt;

    public MockedBufferedReader() {
        super(new InputStreamReader(System.in));
        responseList = new ArrayDeque<>();
    }

    @Override
    @SuppressWarnings("RedundantThrows")
    public String readLine() throws IOException {

        if (responseList.isEmpty()) {
            throw new AssertionError(
                    "No response has been mocked on method: "
                    + "BufferedReader#readLine"
            );
        }

        methodCallCnt++;
        return responseList.poll();
    }

    public MockedBufferedReader addResponse(String response) {
        responseList.add(response);
        return this;
    }

    public MockedBufferedReader addResponses(List<String> responses) {
        responseList.addAll(responses);
        return this;
    }

    public MockedBufferedReader initResponses() {
        responseList.clear();
        return this;
    }

    public int getMethodCallCnt() {
        return methodCallCnt;
    }

    public MockedBufferedReader initMethodCallCnt() {
        methodCallCnt = 0;
        return this;
    }
}
