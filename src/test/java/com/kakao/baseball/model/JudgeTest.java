package com.kakao.baseball.model;

import static org.assertj.core.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class JudgeTest {

	@DisplayName("값과 위치가 같으면 스트라이크로 판정한다.")
	@Test
	void countStrike() {
		BaseballNumbers computer = new BaseballNumbers(1, 2, 3);
		BaseballNumbers user = new BaseballNumbers(1, 4, 5);

		Judge judge = new Judge();
		Result result = judge.judge(computer, user);

		assertThat(result.getStrike()).isEqualTo(1);
		assertThat(result.getBall()).isEqualTo(0);
	}

	@DisplayName("값은 같고 위치가 다르면 볼로 판정한다.")
	@Test
	void countBall() {
		BaseballNumbers computer = new BaseballNumbers(1, 2, 3);
		BaseballNumbers user = new BaseballNumbers(4, 1, 5);

		Judge judge = new Judge();
		Result result = judge.judge(computer, user);

		assertThat(result.getStrike()).isEqualTo(0);
		assertThat(result.getBall()).isEqualTo(1);
	}

	@DisplayName("값이 전부 일치하지 않으면 스트라이크와 볼은 0이다")
	@Test
	void nothing() {
		BaseballNumbers computer = new BaseballNumbers(1, 2, 3);
		BaseballNumbers user = new BaseballNumbers(4, 5, 6);

		Judge judge = new Judge();
		Result result = judge.judge(computer, user);

		assertThat(result.getStrike()).isEqualTo(0);
		assertThat(result.getBall()).isEqualTo(0);
	}
}
