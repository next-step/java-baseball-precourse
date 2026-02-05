package baseball.view;

import java.util.Scanner;

public class InputView {

     Scanner scanner = new Scanner(System.in);

    public String readNumbers() {

        return scanner.nextLine();
    }
}
