# java-baseball-precourse

## 기능 목록

역할과 책임에 따라 **Controller, View, Domain** 세 개의 계층으로 분리되어 있습니다.

-   **Controller (`BaseballController`)**
    -   게임의 전체적인 흐름(시작, 재시작, 종료)을 관리합니다.
    -   사용자 입력에 따라 View와 Domain 객체 간의 상호작용을 조율합니다.


-   **View (`InputView`, `OutputView`)**
    -   사용자와의 모든 상호작용(콘솔 입출력)을 담당합니다.
    -   `InputView`: 사용자로부터 입력을 받습니다.
    -   `OutputView`: 게임 진행 상황, 결과, 오류 메시지 등을 출력합니다.


-   **Domain (`baseball.domain.*`)**

    -   **`BaseballGame`**
        -   한 판의 게임 세션을 관리하며, 게임의 핵심 진행을 책임집니다.
        -   `Computer`를 내부적으로 생성하여 정답 번호를 가집니다.
        -   `playRound(Player)`: 플레이어의 추측을 받아 결과를 `Score`로 반환합니다.
        
    -   **`Computer`**
        -   서로 다른 1~9 사이의 임의의 수 3개(정답 번호)를 생성합니다.
        
    -   **`Player`**
        -   사용자가 입력한 세 자리 숫자를 보유합니다.
        -   **입력값 검증**: 생성 시점에서 입력값이 3자리의 숫자인지, 중복된 숫자가 없는지 등을 검증하고, 유효하지 않으면 `IllegalArgumentException`을 발생시킵니다.

    -   **`Referee`**
        -   `Computer`의 숫자와 `Player`의 숫자를 비교하여 스트라이크와 볼의 개수를 계산하는 정적(static) 유틸리티 메소드를 제공합니다.

    -   **`Score`**
        -   한 라운드의 결과(스트라이크, 볼의 개수)를 저장합니다.
        -   `isFinished()`: 3스트라이크인지 여부를 판단하여 게임 종료 조건을 캡슐화합니다.
        -   `toString()`: "1볼 1스트라이크", "낫싱" 등 출력용 문자열로 변환하는 기능을 제공합니다.

    -   **`GameStatus`**
        -   게임 종료 후 사용자의 선택(재시작/완전 종료) 상태를 관리하는 열거형(Enum)입니다.


