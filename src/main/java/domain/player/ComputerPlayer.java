package domain.player;

import java.util.Random;

public class ComputerPlayer {

    private final int[] numbers;

    public ComputerPlayer() {
        this.numbers = new int[3];
    }

    public int[] getNumbers() {
        return numbers;
    }

    public void setRandomNumbers() {
        Random random = new Random();
        int idx = 0;

        while (idx < 3) {
            int randomNumber = random.nextInt(9) + 1;

            if (!isDuplicate(numbers, randomNumber, idx)) {
                numbers[idx] = randomNumber;
                idx++;
            }
        }
    }

    private boolean isDuplicate(int[] arr, int num, int idx) {
        for (int i = 0; i < idx; i++) {
            if (arr[i] == num) {
                return true;
            }
        }
        return false;
    }
}
