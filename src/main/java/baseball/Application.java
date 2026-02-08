package baseball;

import baseball.application.BaseballRunner;
import baseball.config.AppConfig;

public class Application {
    public static void main(String[] args) {
        AppConfig config = new AppConfig();
        BaseballRunner runner = new BaseballRunner(config);
        runner.run();
    }
}
