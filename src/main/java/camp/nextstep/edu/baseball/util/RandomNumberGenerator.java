package camp.nextstep.edu.baseball.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomNumberGenerator {
    private static final int SIZE = 3;
    private static final int MIN = 1;
    private static final int MAX = 9;

    private final Random random;

    public RandomNumberGenerator() {
        this(new Random());
    }

    RandomNumberGenerator(Random random) {
        this.random = random;
    }

    public List<Integer> generate() {
        List<Integer> numbers = new ArrayList<>();
        while (numbers.size() < SIZE) {
            int candidate = random.nextInt(MAX) + MIN;
            if (numbers.contains(candidate)) {
                continue;
            }
            numbers.add(candidate);
        }
        return numbers;
    }
}
