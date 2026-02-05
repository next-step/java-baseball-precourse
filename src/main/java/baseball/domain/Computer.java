package baseball.domain;

import java.util.List;
import baseball.utils.RandomNumberGenerator;

public class Computer {
    private final List<Integer> numbers;

    public Computer() {
        this.numbers = RandomNumberGenerator.generate();
    }

    public List<Integer> getNumbers() {
        return numbers;
    }
}