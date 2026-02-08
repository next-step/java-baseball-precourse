package baseball.view;

import baseball.model.GameCommand;
import baseball.model.Score;

public class EndConsoleView implements ConsoleView {
    private final Score score;

    public EndConsoleView(Score score) {
        this.score = score;
    }

    @Override
    public String asString() {
        int strikes = score.getStrikes();
        return strikes + "개의 숫자를 모두 맞히셨습니다! 게임 끝\n"
                + "게임 새로 시작하려면 " + GameCommand.RESTART.getCode() + ", 종료하려면 " + GameCommand.EXIT.getCode() + "를 입력하세요.\n";
    }
}
