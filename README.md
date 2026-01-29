# 숫자 야구 게임

## 프로젝트 설명

- 1~9 사이 서로 다른 3자리 숫자를 맞히는 숫자 야구 게임을 구현한다.
- 사용자는 컴퓨터가 만든 3자리 숫자를 맞힐 때까지 입력을 반복한다.
- 입력 결과에 따라 스트라이크/볼/낫싱 힌트를 출력한다.
- 3스트라이크가 되면 게임이 종료되며, 재시작 또는 완전 종료를 선택한다.

## 구현해야 하는 기능

- 컴퓨터의 3자리 숫자 생성 (1~9, 중복 없음)
- 사용자 입력 처리
    - 3자리 숫자 입력
    - 1~9 범위 확인
    - 중복 여부 확인
    - 잘못된 입력 시 `[ERROR]` 메시지 출력 후 재입력
- 결과 판정
    - 스트라이크: 같은 숫자 & 같은 자리
    - 볼: 같은 숫자 & 다른 자리
    - 낫싱: 같은 숫자 없음
- 게임 종료 처리
    - 3스트라이크 시 종료 메시지 출력
    - 재시작(1) / 종료(2) 입력 처리

## 설계

### 패키지 구조 (MVC)

```
baseball/
  BaseballGameApplication.java
  controller/
    BaseballGameController.java
  domain/
    BaseballNumber.java
    BaseballResult.java
  view/
    InputView.java
    OutputView.java
```

### 역할 분리

- **domain**: 숫자 생성/검증, 결과 계산 등 핵심 로직
- **controller**: 게임 진행 흐름 제어
- **view**: 입력 안내/결과 출력

### 핵심 클래스 책임

- `BaseballNumber`: 3자리 숫자 검증 및 생성
- `BaseballResult`: 스트라이크/볼 계산 결과 표현
- `BaseballNumber.random()`: 컴퓨터 숫자 생성
- `BaseballGameController`: 게임 루프, 입력 검증, 재시작 처리
- `InputView` / `OutputView`: 콘솔 입출력 전담

### 구현 순서

1. 전체 뼈대 생성
    - 패키지/클래스 생성
    - 메서드 시그니처만 두고 내부 로직은 TODO 수준으로 둔다.
2. 도메인 내부 로직 구현
    - 숫자 생성/검증, 스트라이크/볼 계산
3. Controller 상세 구현
    - 게임 루프, 입력 검증, 재시작 처리
4. 출력 포맷 마무리
    - 결과 출력 규칙과 안내 메시지 정리
5. 테스트 코드 작성
    - 도메인 로직 단위 테스트(JUnit5 + AssertJ)
