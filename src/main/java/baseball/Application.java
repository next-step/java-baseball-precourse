package baseball;

import java.util.ArrayList;
import java.util.List;

public class Application {
    private final Computer computer;
    private final InputView inputView;
    private final InputValidator validator;
    private final Judge judge;

    public Application() {
        this.computer = new Computer();
        this.inputView = new InputView();
        this.validator = new InputValidator();
        this.judge = new Judge();
    }

    public static void main(String[] args) {
        new Application().run();
    }

    public void run() {
        System.out.println("숫자 야구 게임을 시작합니다.");
        do {
            newGame();
        } while (isRestart());
        System.out.println("숫자 야구 게임을 종료합니다.");
    }

    private boolean isRestart() {
        while (true) {
            try {
                String input = inputView.inputRestartCommand();
                validator.validateRestart(input);
                return input.equals("1");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public void newGame() {
        List<Integer> computerNumbers = computer.generateNumbers();
        System.out.println("정답(테스트용): " + computerNumbers);
        while (true) {
            String userInputStr = getValidInput();

            List<Integer> userNumbers = convertToList(userInputStr);

            String result = judge.compare(computerNumbers, userNumbers);
            System.out.println(result);

            if (result.equals("3스트라이크")) {
                System.out.println("3개의 숫자를 모두 맞혔습니다!");
                break;
            }
        }

    }

    private List<Integer> convertToList(String input) {
        List<Integer> numbers = new ArrayList<>();
        for (char c : input.toCharArray()) {
            numbers.add(Character.getNumericValue(c));
        }
        return numbers;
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