package camp.nextstep.edu.baseball.domain;

import camp.nextstep.edu.baseball.util.RandomNumberGenerator;
import java.util.ArrayList;
import java.util.List;

public class ComputerNumbers {
    private final List<Integer> numbers;

    private ComputerNumbers(List<Integer> numbers) {
        this.numbers = numbers;
    }

    public static ComputerNumbers generate(RandomNumberGenerator generator) {
        return new ComputerNumbers(generator.generate());
    }

    public List<Integer> getNumbers() {
        return new ArrayList<>(numbers);
    }
}
