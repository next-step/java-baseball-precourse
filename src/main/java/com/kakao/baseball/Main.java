package com.kakao.baseball;

import com.kakao.baseball.controller.BaseballController;
import com.kakao.baseball.model.ComputerGenerator;
import com.kakao.baseball.model.InputParser;
import com.kakao.baseball.model.Judge;
import com.kakao.baseball.view.BaseballView;

public class Main {
	public static void main(String[] args) {
		new BaseballController(new BaseballView(), new ComputerGenerator(), new InputParser(), new Judge()).run();
	}
}
