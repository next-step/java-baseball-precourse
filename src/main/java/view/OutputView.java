package view;

public class OutputView {

    private static final String inputMessage = "숫자를 입력해주세요 : ";


    public void printlnMessage(String message) {
        System.out.println(message);
    }

    public void printMessage(String message) {
        System.out.print(message);
    }

    public void printInputMessage() {
        printMessage(inputMessage);
    }

}
