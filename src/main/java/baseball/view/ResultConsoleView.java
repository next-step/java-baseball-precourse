package baseball.view;

import baseball.model.Score;

public class ResultConsoleView implements ConsoleView {
    private final Score score;

    public ResultConsoleView(Score score) {
        this.score = score;
    }

    @Override
    public String asString() {
        if (score.isNothing()) {
            return "낫싱\n";
        }

        StringBuilder sb = new StringBuilder();

        if (score.getStrikes() > 0) {
            sb.append(score.getStrikes()).append("스트라이크 ");
        }
        if (score.getBalls() > 0) {
            sb.append(score.getBalls()).append("볼");
        }

        return sb.toString().trim() + "\n";
    }
}
