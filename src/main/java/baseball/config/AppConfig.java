package baseball.config;

import baseball.controller.BaseballController;
import baseball.utils.ConsoleInputReader;
import baseball.view.ConsoleViewRenderer;

import java.util.Scanner;

public class AppConfig {
    private Scanner scanner() {
        return new Scanner(System.in);
    }

    public ConsoleInputReader inputReader() {
        return new ConsoleInputReader(scanner());
    }

    public ConsoleViewRenderer viewRenderer() {
        return new ConsoleViewRenderer();
    }

    public BaseballController baseballController() {
        return new BaseballController();
    }
}
