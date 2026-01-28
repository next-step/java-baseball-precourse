# 숫자 야구 게임

## 프로젝트 개요
1부터 9까지 서로 다른 숫자로 이루어진 3자리 수를 맞추는 숫자 야구 게임이다.
컴퓨터가 임의의 숫자 3개를 생성하고, 사용자는 숫자를 입력해 힌트를 받으며 정답을 맞힌다.
모든 숫자를 맞히면 게임이 종료되며, 이후 재시작 또는 종료를 선택할 수 있다.

간단한 흐름
- 숫자 입력 → 힌트 출력(스트라이크/볼/낫싱) → 정답 시 종료 메시지 출력 → 재시작/종료 선택

## 구현(레이어드) 체크리스트
### Domain
- [x] ComputerNumbers: 1~9 서로 다른 숫자 3개 생성
- [x] ComputerNumbersTest: 범위/중복 생성 검증
- [x] PlayerNumbers: 입력 파싱 및 검증(길이/숫자/범위/중복)
- [x] PlayerNumbersTest: 파싱 및 예외 케이스 검증
- [x] Judgement: 스트라이크/볼 계산
- [x] JudgementTest: 스트라이크/볼/낫싱 케이스 검증
- [ ] HintResult: 판정 결과 값 객체(스트라이크/볼/낫싱)
- [ ] HintResultTest: 결과 값 객체 규칙 검증

### Application
- [ ] GameService: 정답 생성과 판정 흐름 연결
- [ ] GameService: 3스트라이크 종료 판단
- [ ] GameService: 재시작/종료 분기 처리

### UI
- [ ] InputView: 숫자 입력, 재시작 선택 입력
- [ ] OutputView: 힌트/종료 메시지 출력
- [ ] ErrorHandler: `[ERROR]` 메시지 출력 후 진행 유지

## 제약사항
- indent depth 2 이하
- `else`/`switch` 미사용
- 메서드 길이 15라인 이하
- Stream API 미사용(람다 가능)
- 도메인 로직과 UI 로직 분리
