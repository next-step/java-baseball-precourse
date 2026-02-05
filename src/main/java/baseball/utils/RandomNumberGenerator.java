package baseball.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomNumberGenerator {

    public static List<Integer> generate() {
        List<Integer> numbers = new ArrayList<>();
        Random random = new Random();

        while (numbers.size() < 3) {
            int randomNumber = random.nextInt(9) + 1;
            addIfUnique(numbers, randomNumber);
        }
        return numbers;
    }

    private static void addIfUnique(List<Integer> list, int number) {
        if (!list.contains(number)) {
            list.add(number);
        }
    }
}