package com;

import com.core.Calculator;
import com.core.Game;
import com.core.NumberGenerator;
import com.dto.Number;
import com.dto.Score;
import com.io.NumberFormatter;
import com.io.NumberReceiver;
import com.io.Printer;
import com.io.YesOrNoFormatter;
import com.io.YesOrNoReceiver;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.security.SecureRandom;
import java.util.Random;
import java.util.logging.Logger;

public class Application {

    private static final Random RANDOM;
    private static final int
            NUMBER_LOWER_BOUND_INCLUSIVE,
            NUMBER_UPPER_BOUND_EXCLUSIVE;
    private static final NumberGenerator NUMBER_GENERATOR;

    private static final BufferedReader BUFFERED_READER;

    private static final Printer PRINTER;
    private static final NumberFormatter NUMBER_FORMATTER;
    private static final NumberReceiver NUMBER_RECEIVER;
    private static final YesOrNoFormatter YES_OR_NO_FORMATTER;
    private static final YesOrNoReceiver YES_OR_NO_RECEIVER;

    private static final Calculator CALCULATOR;

    private static final Logger LOGGER;
    private static final boolean DEBUG = false;

    static {
        RANDOM = new SecureRandom();

        NUMBER_LOWER_BOUND_INCLUSIVE = 1;
        NUMBER_UPPER_BOUND_EXCLUSIVE = 10;

        NUMBER_GENERATOR = new NumberGenerator(
                RANDOM,
                NUMBER_LOWER_BOUND_INCLUSIVE, NUMBER_UPPER_BOUND_EXCLUSIVE
        );

        BUFFERED_READER = new BufferedReader(
                new InputStreamReader(System.in)
        );

        PRINTER = new Printer();
        NUMBER_FORMATTER = new NumberFormatter();
        NUMBER_RECEIVER = new NumberReceiver(
                BUFFERED_READER, NUMBER_FORMATTER
        );
        YES_OR_NO_FORMATTER = new YesOrNoFormatter();
        YES_OR_NO_RECEIVER = new YesOrNoReceiver(
                BUFFERED_READER, YES_OR_NO_FORMATTER
        );

        CALCULATOR = new Calculator();

        LOGGER = Logger.getLogger(Application.class.getName());
    }

    public static void main(String[] args) {
        printWelcomeMessage();

        // game loop 를 만들어 게임을 시작, 종료, 재시작한다.
        Internal gameLoop = new Internal();
        while (true) {

            System.out.print("\n------------------------------------------------------------\n");

            boolean retryGame = gameLoop.runGame();

            if (!retryGame) {
                System.out.print("""
                        
                        --<: 게임을 종료합니다. (^^)7
                        """);
                break;
            }
        }

        printGoodbyeMessage();
    }

    public static void printWelcomeMessage() {
        System.out.print("""
                 ------------------------------
                |         Hello world!         |
                 ------------------------------
                """);
    }

    public static void printGoodbyeMessage() {
        System.out.print("""
                ------------------------------------------------------------
                
                 --------------------------------
                |         Goodbye world!         |
                 --------------------------------
                """);
    }

    private static class Internal {

        /**
         * 한 게임을 진행하고 재시작 여부를 반환한다.
         *
         * @return 게임 재시작 여부
         */
        private boolean runGame() {
            System.out.print("""
                    \n--o: 게임 난수 생성중...
                    """);

            // 새로운 게임을 생성한다.
            Game game = this.initGame();

            System.out.print("""
                    -->: 게임 난수 생성 완료. 숫자 야구 게임이 시작되었습니다!
                    
                    """);

            // 게임이 끝날때까지 진행한다.
            while (true) {
                Number userNumber = game.queryNumberInputAndReceive();

                Score score = game.calcScoreAndPrintResult(userNumber);

                if (score.isPerfect()) {
                    break;
                }
            }

            // 게임 재시작 여부를 반환한다.
            return game.queryRetryYesOrNoAndReceive();
        }

        /**
         * 새로운 게임을 생성해 제공한다.
         */
        private Game initGame() {
            Number gameNumber = NUMBER_GENERATOR.getRandomNumber();

            System.out.println(gameNumber);

            if (DEBUG) {
                LOGGER.info("Game number :" + gameNumber);
            }

            return new Game(
                    gameNumber, PRINTER,
                    NUMBER_RECEIVER, YES_OR_NO_RECEIVER,
                    CALCULATOR
            );
        }
    }
}
