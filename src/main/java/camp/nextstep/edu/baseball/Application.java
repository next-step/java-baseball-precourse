package camp.nextstep.edu.baseball;

import camp.nextstep.edu.baseball.controller.GameController;
import camp.nextstep.edu.baseball.domain.ResultCalculator;
import camp.nextstep.edu.baseball.domain.RestartValidator;
import camp.nextstep.edu.baseball.util.RandomNumberGenerator;
import camp.nextstep.edu.baseball.view.InputView;
import camp.nextstep.edu.baseball.view.OutputView;

public class Application {
    public static void main(String[] args) {
        GameController controller = new GameController(
                new InputView(),
                new OutputView(),
                new RestartValidator(),
                new ResultCalculator(),
                new RandomNumberGenerator()
        );
        controller.run();
    }
}
