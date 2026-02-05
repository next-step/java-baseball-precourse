package baseball.view;

public class OutputView {
    public void printError(String message) {
        System.out.println(message);
    }

    public void printInputRequest() {
        System.out.print("숫자를 입력해 주세요 : ");
    }

    public void printScore(String string) {
        System.out.println(string);
    }

    public void printGameEnd() {
        System.out.println("3개의 숫자를 모두 맞히셨습니다! 게임 끝\n" +
                "게임을 새로 시작하려면 1, 종료하려면 2를 입력하세요.");
        
    }
}
