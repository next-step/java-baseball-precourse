package camp.nextstep.edu.baseball.view;

import camp.nextstep.edu.baseball.domain.Result;

public class OutputView {
    public void printGuessPrompt() {
        System.out.print("숫자를 입력해주세요 : ");
    }

    public void printRestartPrompt() {
        System.out.print("게임을 새로 시작하려면 1, 종료하려면 2를 입력하세요.");
    }

    public void printResult(Result result) {
        if (result.isNothing()) {
            System.out.println("낫싱");
            return;
        }
        System.out.println(buildResultMessage(result));
    }

    public void printEndMessage() {
        System.out.println("3개의 숫자를 모두 맞히셨습니다! 게임 끝");
    }

    public void printError(String message) {
        System.out.println(message);
    }

    private String buildResultMessage(Result result) {
        StringBuilder message = new StringBuilder();
        appendStrikes(message, result.getStrikes());
        appendBalls(message, result.getBalls());
        return message.toString();
    }

    private void appendStrikes(StringBuilder message, int strikes) {
        if (strikes == 0) {
            return;
        }
        message.append(strikes).append("스트라이크");
    }

    private void appendBalls(StringBuilder message, int balls) {
        if (balls == 0) {
            return;
        }
        if (message.length() > 0) {
            message.append(" ");
        }
        message.append(balls).append("볼");
    }
}
