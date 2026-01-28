package view;

import util.StringUtils;

import java.io.BufferedReader;

import java.io.InputStreamReader;

public class InputView {

    private final BufferedReader reader;

    public InputView() {
        this.reader = new BufferedReader(new InputStreamReader(System.in));
    }

    public int[] getUserNumbers() throws Exception {
        String inputString = reader.readLine();
        return StringUtils.parseStringToIntArray(inputString);
    }

    public int getResumeOption()  throws Exception {
        String inputString = reader.readLine();
        return Integer.parseInt(inputString);
    }

}