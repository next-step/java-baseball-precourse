package baseball;

import java.util.Scanner;

public class InputView {
    private final Scanner scanner;

    public InputView() {
        this.scanner = new Scanner(System.in);
    }

    public String inputUserNumber() {
        System.out.print("숫자를 입력해 주세요 : ");
        return scanner.nextLine(); // 사용자가 친 내용을 문자열로 다 가져옴
    }

    public String inputRestartCommand() {
        System.out.println("게임을 새로 시작하려면 1, 종료하려면 2를 입력하세요.");
        return scanner.nextLine();
    }
}
