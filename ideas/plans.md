# 개발 계획 (상세)

## 기본 원칙
- 기능 단위로 구현하고 기능 단위로 커밋한다.
- AngularJS Commit Message Conventions 형식: `<type>(<scope>): <subject>`
- 자바 컨벤션 준수, indent depth 2 이하, stream api 미사용, else/switch 미사용, 메소드 15라인 이하.
- UI와 도메인 로직 분리, MVC 기반으로 모델에 단위 테스트 집중.
- JUnit5 + AssertJ 사용.

## 준비 작업
- `README.md`에 기능 목록을 먼저 정리한다.
- 패키지 구조 확정: `controller`, `view`, `domain`, `util` (필요 시 `dto`).

## 파일/폴더 구조 (초안)
- `src/main/java/.../Application.java`
- `src/main/java/.../controller/GameController.java`
- `src/main/java/.../view/InputView.java`
- `src/main/java/.../view/OutputView.java`
- `src/main/java/.../domain/ComputerNumbers.java`
- `src/main/java/.../domain/GuessNumbers.java`
- `src/main/java/.../domain/Result.java`
- `src/main/java/.../domain/ResultCalculator.java`
- `src/main/java/.../domain/InputValidator.java`
- `src/main/java/.../util/RandomNumberGenerator.java`
- `src/test/java/.../domain/ComputerNumbersTest.java`
- `src/test/java/.../domain/GuessNumbersTest.java`
- `src/test/java/.../domain/ResultCalculatorTest.java`
- `src/test/java/.../domain/InputValidatorTest.java`

## 클래스 책임 및 메소드 스케치

### Application
- `public static void main(String[] args)`에서 `GameController` 실행.

### GameController
- 책임: 게임 루프, 재시작 흐름, 예외 처리.
- 메소드 예시
  - `void run()`
  - `void playGame()`
  - `boolean askRestart()`
  - `GuessNumbers readGuess()`

### InputView / OutputView
- InputView: 입력만 담당.
  - `String readGuessInput()`
  - `String readRestartInput()`
- OutputView: 출력만 담당.
  - `void printResult(Result result)`
  - `void printStartMessage()`
  - `void printEndMessage()`
  - `void printError(String message)`

### ComputerNumbers
- 책임: 컴퓨터 숫자 보관/생성.
- 메소드 예시
  - `static ComputerNumbers generate(RandomNumberGenerator generator)`
  - `List<Integer> getNumbers()`

### GuessNumbers
- 책임: 사용자 입력 숫자 값 객체.
- 메소드 예시
  - `static GuessNumbers from(String input)`
  - `List<Integer> getNumbers()`

### InputValidator
- 책임: 입력 검증, 잘못된 경우 `IllegalArgumentException` with `[ERROR]`.
- 메소드 예시
  - `void validateGuess(String input)`
  - `void validateRestart(String input)`

### Result
- 책임: 스트라이크/볼 상태 값 객체.
- 메소드 예시
  - `int getStrikes()`
  - `int getBalls()`
  - `boolean isNothing()`
  - `boolean isThreeStrikes()`

### ResultCalculator
- 책임: 정답과 입력 비교.
- 메소드 예시
  - `Result calculate(ComputerNumbers answer, GuessNumbers guess)`

### RandomNumberGenerator
- 책임: 1~9 중 중복 없는 3자리 생성.
- 메소드 예시
  - `List<Integer> generate()`

## 테스트 설계 (도메인 중심)

### ComputerNumbersTest
- 생성된 숫자 개수 3개.
- 1~9 범위 내.
- 중복 없음.

### GuessNumbersTest
- 정상 입력: "123" -> 3개 숫자.
- 비정상 입력: 길이 3 아님, 숫자 아님, 중복 있음, 0 포함.

### InputValidatorTest
- `validateGuess`가 잘못된 입력에 대해 `[ERROR]` 메시지 포함 예외 발생.
- `validateRestart`는 "1" 또는 "2"만 허용.

### ResultCalculatorTest
- 정답 425 vs 입력 123 -> 1S 0B.
- 정답 425 vs 입력 456 -> 1S 1B.
- 정답 425 vs 입력 789 -> 0S 0B.
- 3스트라이크 판정.

## 기능 단위 개발 계획 (커밋 단위)

### 1. 기능 목록 정리
- `README.md`에 기능 목록 작성.
- 커밋: `docs(readme): add feature checklist`

### 2. 도메인 뼈대 + 유틸
- `RandomNumberGenerator`, `ComputerNumbers`, `GuessNumbers` 스켈레톤.
- 커밋: `feat(domain): add core number models`

### 3. 결과 계산 로직
- `Result`, `ResultCalculator` 구현.
- 커밋: `feat(domain): add result calculation`

### 4. 입력 검증 로직
- `InputValidator` 구현, 예외 메시지 포맷 통일.
- 커밋: `feat(domain): add input validation`

### 5. MVC 게임 흐름
- `InputView`, `OutputView`, `GameController`, `Application` 구현.
- 재시작/종료 흐름 구현.
- 커밋: `feat(controller): implement game loop`

### 6. 모델 단위 테스트
- 도메인 테스트 작성.
- 커밋: `test(domain): add unit tests`

### 7. 규칙 리팩터링
- 메소드 15라인 이하, indent depth 2 이하, else/switch 제거 확인.
- 커밋: `refactor: enforce coding constraints`

## 커밋 규칙 예시
- docs: 문서/기능 목록
- feat: 기능 구현
- test: 테스트 추가
- refactor: 구조 개선/규칙 준수 리팩터링
