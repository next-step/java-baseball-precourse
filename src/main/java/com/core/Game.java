package com.core;

import com.dto.Number;
import com.dto.Score;
import com.io.NumberReceiver;
import com.io.Printer;
import com.io.YesOrNoReceiver;
import java.util.Optional;

/**
 * 어느 한 야구 게임을 의미하는 클래스
 */
public class Game {

    /**
     * 게임 정답
     */
    private final Number gameNumber;

    private final Printer printer;
    private final NumberReceiver numberReceiver;
    private final YesOrNoReceiver yesOrNoReceiver;

    private final Calculator calculator;

    public Game(
            Number gameNumber, Printer printer,
            NumberReceiver numberReceiver, YesOrNoReceiver yesOrNoReceiver,
            Calculator calculator
    ) {
        this.gameNumber = gameNumber;
        this.printer = printer;
        this.numberReceiver = numberReceiver;
        this.yesOrNoReceiver = yesOrNoReceiver;
        this.calculator = calculator;
    }

    /**
     * 콘솔로 숫자를 입력받아 제공한다.
     * <p>
     * 올바른 입력을 받을때까지 무한정 loop 한다.
     */
    public Number queryNumberInputAndReceive() {
        Number userNumber = null;

        while (userNumber == null) {
            // 숫자 입력해달라고 출력한다.
            printer.printNumberInputQuery();

            // 입력 받는다.
            Optional<Number> opt = numberReceiver.receiveInput();

            // 올바르지 않은 입력이다.
            if (opt.isEmpty()) {
                printer.printInvalidNumberInput();
                continue;
            }

            userNumber = opt.get();
        }

        return userNumber;
    }

    /**
     * 게임 정답과 비교해 결과를 생성하고 콘솔에 출력한다.
     */
    public Score calcScoreAndPrintResult(Number userNumber) {
        Score score = calculator.calcScore(gameNumber, userNumber);

        printer.printScore(score);

        return score;
    }

    /**
     * 콘솔로 게임 재시작 여부 입력을 받는다.
     */
    public boolean queryRetryYesOrNoAndReceive() {
        printer.printGameRetryQuery();
        return yesOrNoReceiver.receiveInput()
                .orElse(false);
    }
}
