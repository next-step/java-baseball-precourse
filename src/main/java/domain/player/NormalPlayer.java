package domain.player;

public class NormalPlayer {

    private final int[] numbers;

    public  NormalPlayer() {
        this.numbers = new int[3];
    }

    public int[] getNumbers() {
        return numbers;
    }

    public void updateNumbers(int n1, int n2, int n3) {
        this.numbers[0] = n1;
        this.numbers[1] = n2;
        this.numbers[2] = n3;
    }
}
