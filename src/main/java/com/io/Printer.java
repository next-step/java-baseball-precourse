package com.io;

import com.dto.Score;

public class Printer {

    @SuppressWarnings("unused")
    public static final String
            RED = "\u001B[31m",
            GREEN = "\u001B[32m",
            YELLOW = "\u001B[33m",
            BLUE = "\u001B[34m",
            MAGENTA = "\u001B[35m",
            CYAN = "\u001B[36m",
            RESET = "\33[39m";


    public void printNumberInputQuery() {
        System.out.printf("""
                        %s----<: 숫자를 입력해주세요 :%s\s""",
                CYAN, RESET);
    }

    public void printInvalidNumberInput() {
        System.out.printf("""
                        %s----x: 입력이 올바르지 않습니다...  (x.x)
                             : 1 - 9 범위의 숫자 3 개를 중복없이 제공해 주세요!%s
                        
                        """,
                RED, RESET
        );
    }

    public void printScore(Score score) {
        if (score.isNothing()) {
            System.out.printf("""
                            %s---->: [ Nothing ] \t아무런 숫자도 겹치지 않네요  \\(i,i)/%s
                            
                            """,
                    YELLOW, RESET
            );
            return;
        }

        int numOfStrikes = score.numOfStrikes();
        int numOfBalls = score.numOfBalls();

        System.out.printf("""
                        %s---->: [ 스트라이크 : %1d, 볼 : %1d ]  (O.O)%s
                        
                        """,
                BLUE, numOfStrikes, numOfBalls, RESET
        );
    }

    public void printGameRetryQuery() {
        System.out.printf("""
                        %s----o: 정답입니다! (^o^)
                             : 게임을 다시 시작하시겠습니까? (Y):%s\s""",
                MAGENTA, RESET
        );
    }
}
