package baseball;

import java.util.List;

public class Application {
    private final Computer computer;
    private final InputView inputView;
    private final InputValidator validator;

    public Application() {
        this.computer = new Computer();
        this.inputView = new InputView();
        this.validator = new InputValidator();
    }

    public static void main(String[] args) {
        new Application().run();
    }

    public void run() {
        System.out.println("Hello 숫자 야구");

        List<Integer> numbers = computer.generateNumbers();

        String userInput = getValidInput();

        System.out.println("User input: " + userInput);

    }

    private String getValidInput() {
        while (true) {
            try {
                String input = inputView.inputUserNumber();
                validator.validate(input);
                return input;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}