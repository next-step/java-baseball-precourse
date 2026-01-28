package model.player;

public class NormalPlayer {

    private final int[] numbers;

    public  NormalPlayer() {
        this.numbers = new int[3];
    }

    public int[] getNumbers() {
        return numbers;
    }

    public void updateNumbers(int[] inputNumbers) {
        this.numbers[0] = inputNumbers[0];
        this.numbers[1] = inputNumbers[1];
        this.numbers[2] = inputNumbers[2];
    }
}
