package baseball;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        System.out.println("Hello 숫자 야구");

        Computer computer = new Computer();
        List<Integer> numbers = computer.generateNumbers();

        System.out.println("Computer's number: " + numbers);

        InputView inputView = new InputView();
        String userInput = inputView.inputUserNumber();

        System.out.println("User input: " + userInput);
    }
}