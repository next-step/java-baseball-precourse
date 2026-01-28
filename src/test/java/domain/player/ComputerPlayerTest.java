package domain.player;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ComputerPlayerTest {

    @Test
    @DisplayName("생성된 모든 숫자는 1 이상 9 이하의 정수여야 한다")
    void testNumbersWithinRange() {
        ComputerPlayer player = new ComputerPlayer();

        for (int i = 0; i < 100; i++) {
            player.setRandomNumbers();
            int[] numbers = player.getNumbers();

            for (int num : numbers) {
                assertTrue(num >= 1 && num <= 9,
                        "1~9의 범위를 벗어난 숫자가 존재합니다: " + num);
            }
        }
    }

    @Test
    @DisplayName("생성된 3개의 숫자는 서로 중복되지 않아야 한다")
    void testNoDuplicateNumbers() {
        ComputerPlayer player = new ComputerPlayer();

        for (int i = 0; i < 100; i++) {
            player.setRandomNumbers();
            int[] result = player.getNumbers();

            Set<Integer> numberSet = new HashSet<>();
            for (int num : result) {
                numberSet.add(num);
            }

            assertEquals(3, numberSet.size(), "생성된 숫자 3개 중 중복된 숫자가 존재합니다.");
        }
    }
}