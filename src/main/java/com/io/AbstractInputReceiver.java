package com.io;

import com.exception.InvalidFormatException;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Optional;
import java.util.logging.Logger;

/**
 * 콘솔 입력을 {@code T} 로 만들어 주는 추상 클래스
 *
 * @param <T> format 되길 원하는 형태
 * @see Formatter
 */
public abstract class AbstractInputReceiver<T> {

    private final BufferedReader br;
    private final Formatter<T> formatter;

    private final Logger log;
    private final boolean DEBUG;

    protected AbstractInputReceiver(BufferedReader br, Formatter<T> formatter) {
        this(br, formatter, false);
    }

    protected AbstractInputReceiver(BufferedReader br, Formatter<T> formatter, boolean debug) {
        this.br = br;
        this.formatter = formatter;
        DEBUG = debug;
        this.log = Logger.getLogger(this.getClass().getName());
    }

    /**
     * IO 로부터 입력받아 원하는 형태로 format, Optional 로 감싸 제공하는 메서드
     *
     * @return format 하다 실패했을 땐 {@code Optional.empty()}
     * @see Formatter#format(String)
     */
    public final Optional<T> receiveInput() {
        T result = null;

        try {
            String input = br.readLine();       // io 로 입력을 받아
            result = formatter.format(input);   // formatter 로 정제한다.
        } catch (IOException | InvalidFormatException e) {
            // 에러 터지면 유감
            if (DEBUG) {
                log.info(String.format(
                        "Failed to format input: (%s)%s",
                        e.getClass().getSimpleName(),
                        e.getMessage()
                ));
            }
        }

        return Optional.ofNullable(result);
    }
}
