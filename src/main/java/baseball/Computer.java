package baseball;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Computer {
    public List<Integer> generateNumbers() {
        List<Integer> computer = new ArrayList<>();
        Random random = new Random();

        while (computer.size() < 3) {
            int randomNumber = random.nextInt(9) + 1;

            if (!computer.contains(randomNumber)) {
                computer.add(randomNumber);
            }
        }
        return computer;
    }

}
