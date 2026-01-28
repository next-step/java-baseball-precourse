package view;

import util.StringUtils;

import java.io.BufferedReader;

import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class InputView {

    private final BufferedReader reader;

    public InputView() {
        this.reader = new BufferedReader(new InputStreamReader(System.in));
    }

    public int[] getUserNumbers() throws Exception {
        String inputString = reader.readLine();
        checkInputFormat(inputString);
        return StringUtils.parseStringToIntArray(inputString);
    }

    public int getResumeOption()  throws Exception {
        String inputString = reader.readLine();
        checkResumeInputFormat(inputString);
        return Integer.parseInt(inputString);
    }

    private void checkInputFormat(String inputString)  throws Exception {
        validateIntegerInput(inputString);
        validateIntegerLength(inputString, 3);
        validateNotZero(inputString);
        validateDuplicatedNumber(inputString);
    }

    public void checkResumeInputFormat(String inputString) throws Exception{
        validateIntegerInput(inputString);
        validateIntegerLength(inputString, 1);
        validateResumeFormat(inputString);
    }

    private void validateIntegerInput(String inputString) throws Exception{
        if (!isInteger(inputString)) {
            throw new IllegalArgumentException("[ERROR] 숫자만 입력 가능합니다.");
        }
    }

    private boolean isInteger(String inputString) throws Exception {
        try {
            Integer.parseInt(inputString);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private void validateIntegerLength(String inputString, int N) throws Exception {
        if (inputString.length() != N) {
            throw new IllegalArgumentException("[ERROR] " + N + "자리의 숫자여야 합니다.");
        }
    }

    private void validateNotZero(String inputString) throws Exception {
        if (inputString.contains("0")) {
            throw new IllegalArgumentException("[ERROR] 0은 포함될 수 없습니다.");
        }
    }

    private void validateDuplicatedNumber(String inputString) throws Exception {
        String[] array = inputString.split("");
        Set<String> set = new HashSet<>(Arrays.asList(array));
        if (set.size() != array.length) {
            throw new IllegalArgumentException("[ERROR] 중복된 숫자가 있습니다.");
        }
    }

    private void validateResumeFormat(String inputString) throws Exception {
        if (!inputString.equals("1") && !inputString.equals("2")) {
            throw new IllegalArgumentException("[ERROR] 1 또는 2만 입력 가능합니다.");
        }
    }

    public void close() throws IOException {
        reader.close();
    }

}