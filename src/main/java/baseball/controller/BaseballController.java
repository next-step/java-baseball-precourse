package baseball.controller;

import baseball.model.Answer;
import baseball.model.BaseballNumber;
import baseball.model.GameCommand;
import baseball.model.Score;

public class BaseballController {
    public Score guess(Answer answer, String number) {
        BaseballNumber guessNumber = BaseballNumber.fromString(number);
        return answer.compare(guessNumber);
    }

    public GameCommand decideNextAction(String input) {
        return GameCommand.from(input);
    }
}
