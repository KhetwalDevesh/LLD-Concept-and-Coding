# Cricbuzz LLD — Flow, Entities & Methods

Reference for the implementation under `LLD/Cricbuzz/`.

> **See diagrams rendered (not as text):** open  
> [`CRICBUZZ_FLOW.html`](./CRICBUZZ_FLOW.html)  
> in Chrome/Safari (double-click or “Open with Live Server”).  
> Cursor’s raw `.md` editor shows Mermaid as text; the HTML page draws the boxes.

---

## 0. Board-style architecture (like interview whiteboard)

```mermaid
flowchart TD
    Main --> Match
    Team --> PlayerBattingController
    Team --> PlayerBowlingController

    Match --> Inning
    PlayerBattingController --> Inning
    PlayerBowlingController --> Inning
    MatchType --> Inning

    Inning --> Over
    Over --> Ball
    Ball --> Observers

    Observers --> BattingCard
    Observers --> BowlingCard
```

---

## 1. Package / entity map

```text
Cricbuzz/
├── Main.java
├── Match.java
├── enums/
│   ├── BallType, PlayerType, RunType, WicketType
├── models/
│   ├── Person, Player, Team, Ball, Over, Inning, Wicket
│   ├── MatchTypes/   MatchType, T20Match, OneDayMatch
│   └── ScoreCard/    BattingScoreCard, BowlingScoreCard
├── Controllers/
│   ├── PlayerBattingController
│   └── PlayerBowlingController
└── observers/
    ├── ScoreUpdater
    ├── BattingScoreUpdater
    └── BowlingScoreUpdater
```

---

## 2. Entity relationship (class diagram)

```mermaid
classDiagram
    direction TB

    class Main {
        +main(String[])
        -addTeam(String) Team
        -player(String, PlayerType) Player
    }

    class Match {
        Team teamA
        Team teamB
        Team tossWinner
        Date matchDate
        String venue
        Inning[] innings
        MatchType matchType
        +startMatch()
    }

    class MatchType {
        <<interface>>
        +noOfOvers() int
        +maxOverCountBowlers() int
    }
    class T20Match
    class OneDayMatch
    MatchType <|.. T20Match
    MatchType <|.. OneDayMatch

    class Team {
        String teamName
        Queue~Player~ playing11
        List~Player~ bench
        boolean isWinner
        +chooseNextBatsman()
        +nextBowler(int)
        +getStriker() Player
        +getNonStriker() Player
        +setStriker(Player)
        +setNonStriker(Player)
        +getCurrentBowler() Player
        +printBattingScoreCard()
        +printBowlingScoreCard()
        +getTotalRuns() int
    }

    class PlayerBattingController {
        Queue~Player~ yetToPlay
        Player striker
        Player nonStriker
        +getNextPlayer()
        +getStriker()
        +getNonStriker()
        +setStriker(Player)
        +setNonStriker(Player)
    }

    class PlayerBowlingController {
        Deque~Player~ bowlers
        Map~Player,Integer~ oversCount
        Player currentBowler
        +getNextBowler(int)
        +getCurrentBowler()
    }

    class Person {
        String name
        int age
        String address
    }

    class Player {
        Person person
        PlayerType playerType
        BattingScoreCard battingCard
        BowlingScoreCard bowlingCard
        +printBattingScoreCard()
        +printBowlingScoreCard()
    }

    class BattingScoreCard {
        int totalRuns
        int totalBallsPlayed
        int totalFours
        int totalSixes
        Wicket wicketDetails
    }

    class BowlingScoreCard {
        int oversDelivered
        int runsGiven
        int wicketsTaken
        int noBallCount
        int wideBallCount
    }

    class Inning {
        Team battingTeam
        Team bowlingTeam
        MatchType matchType
        List~Over~ overs
        +start(int runsToWin)
        +getTotalRuns() int
    }

    class Over {
        int overNumber
        Player bowledBy
        List~Ball~ balls
        int extraBallsCount
        +startOver(Team, Team, int) boolean
    }

    class Ball {
        int ballNumber
        BallType ballType
        RunType runType
        Player playedBy
        Player bowledBy
        Wicket wicketDetails
        List~ScoreUpdater~ updaters
        +completeBall(Team, Team, Over)
        -randomRun() RunType
    }

    class Wicket {
        WicketType wicketType
        Player takenBy
        Over over
        Ball ball
    }

    class ScoreUpdater {
        <<interface>>
        +update(Ball)
    }
    class BattingScoreUpdater
    class BowlingScoreUpdater
    ScoreUpdater <|.. BattingScoreUpdater
    ScoreUpdater <|.. BowlingScoreUpdater

    Main --> Match : creates
    Main --> Team : addTeam
    Match --> Team
    Match --> Inning
    Match --> MatchType
    Inning --> Team
    Inning --> Over
    Inning --> MatchType
    Over --> Ball
    Over --> Player : bowledBy
    Ball --> Player
    Ball --> Wicket
    Ball --> ScoreUpdater : notifies
    Team --> Player
    Team --> PlayerBattingController
    Team --> PlayerBowlingController
    Player --> Person
    Player --> BattingScoreCard
    Player --> BowlingScoreCard
    BattingScoreCard --> Wicket
    Wicket --> Player
    Wicket --> Over
    Wicket --> Ball
```

---

## 3. End-to-end runtime flowchart

```mermaid
flowchart TD
    A[Main.main] --> B[addTeam India / Pakistan]
    B --> C[new Match + T20Match]
    C --> D[Match.startMatch]

    D --> E[Toss → tossWinner]
    E --> F[Inning 1: batting=tossWinner]
    F --> G["innings[0].start(-1)"]
    G --> H[Inning 2: roles swap]
    H --> I["innings[1].start(target = innings1Runs + 1)"]
    I --> J[Print scorecards / declare winner]

    G --> K[Inning.start]
    I --> K

    K --> L[chooseNextBatsman → openers]
    L --> M{More overs left?}
    M -->|yes| N[nextBowler maxOversPerBowler]
    N --> O[new Over + startOver]
    O --> P{Chase won or all out?}
    P -->|yes| Q[Break innings]
    P -->|no| R[Swap strike end of over]
    R --> M
    M -->|no| S[Inning complete]
```

---

## 4. Inning → Over → Ball detail

```mermaid
flowchart TD
    subgraph INNING["Inning.start(runsToWin)"]
        I1[chooseNextBatsman]
        I2[for over = 1 .. MatchType.noOfOvers]
        I3[bowlingTeam.nextBowler]
        I4[Over.startOver]
        I5[Swap striker / non-striker]
        I1 --> I2 --> I3 --> I4 --> I5 --> I2
    end

    subgraph OVER["Over.startOver"]
        O1[ballCount = 1]
        O2{ballCount <= 6?}
        O3[new Ball + completeBall]
        O4{NORMAL delivery?}
        O5[ballCount++ ; save ball]
        O6{Wicket?}
        O7[chooseNextBatsman]
        O8{runs >= target?}
        O9[batting.isWinner = true; return true]
        O10[extraBallsCount++]
        O1 --> O2
        O2 -->|yes| O3 --> O4
        O4 -->|yes| O5 --> O6
        O6 -->|yes| O7
        O6 -->|no| O8
        O7 --> O8
        O8 -->|yes| O9
        O8 -->|no| O2
        O4 -->|no| O10 --> O2
        O2 -->|no| O11[return false]
    end

    subgraph BALL["Ball.completeBall"]
        B1[striker = playedBy; bowler = bowledBy]
        B2{random wicket ~20%?}
        B3[Wicket + striker=null]
        B4[randomRun 0-6]
        B5{ONE or THREE?}
        B6[Swap strike]
        B7[Notify ScoreUpdaters]
        B1 --> B2
        B2 -->|yes| B3 --> B7
        B2 -->|no| B4 --> B5
        B5 -->|yes| B6 --> B7
        B5 -->|no| B7
    end

    I4 --> O1
    O3 --> B1
    B7 --> U1[BattingScoreUpdater.update]
    B7 --> U2[BowlingScoreUpdater.update]
```

---

## 5. Sequence: one ball

```mermaid
sequenceDiagram
    participant Inn as Inning
    participant BowlCtrl as PlayerBowlingController
    participant Over as Over
    participant Ball as Ball
    participant BatCtrl as PlayerBattingController
    participant BatUp as BattingScoreUpdater
    participant BowlUp as BowlingScoreUpdater

    Inn->>BowlCtrl: getNextBowler(max)
    Inn->>Over: startOver(batting, bowling, target)
    loop up to 6 legal balls
        Over->>Ball: completeBall(...)
        Ball->>BatCtrl: getStriker / maybe swap / setStriker(null)
        Ball->>BatUp: update(ball)
        Ball->>BowlUp: update(ball)
        alt wicket
            Over->>BatCtrl: getNextPlayer via chooseNextBatsman
        end
        alt chase complete
            Over-->>Inn: true (won)
        end
    end
    Inn->>BatCtrl: swap strike end of over
```

---

## 6. Bowler rotation (T20)

```mermaid
flowchart LR
    subgraph Deque
        D[B1 B2 B3 B4 B5 B6]
    end
    D -->|poll front| C[currentBowler]
    C -->|overs++ |
    C -->|if overs < 4 addLast| D
    C -->|if overs == 4 remove| X[Out of attack]
```

| Format | `noOfOvers()` | `maxOverCountBowlers()` |
|--------|---------------|-------------------------|
| T20    | 20            | 4                       |
| ODI    | 50            | 10                      |

---

## 7. Entities & methods cheat sheet

### `Main`
| Method | Role |
|--------|------|
| `main` | Build 2 teams, create Match, `startMatch()` |
| `addTeam(name)` | Build XI queue + bowler list + Team |
| `player(name, type)` | Person + Player |

### `Match`
| Method | Role |
|--------|------|
| ctor | Store teams, venue, date, MatchType |
| `startMatch()` | Toss → 2 innings → print / winner |

### `MatchType` (+ T20 / ODI)
| Method | Role |
|--------|------|
| `noOfOvers()` | Overs in innings |
| `maxOverCountBowlers()` | Cap per bowler |

### `Team`
| Method | Role |
|--------|------|
| `chooseNextBatsman()` | Delegate batting controller |
| `nextBowler(max)` | Delegate bowling controller |
| `get/set Striker/NonStriker` | Crease state |
| `getCurrentBowler()` | Who is bowling |
| `getTotalRuns()` | Sum batting cards |
| `printBatting/BowlingScoreCard()` | Display |

### `PlayerBattingController`
| Method | Role |
|--------|------|
| `getNextPlayer()` | Fill null striker/non-striker from queue |
| getters/setters | Crease management |

### `PlayerBowlingController`
| Method | Role |
|--------|------|
| `getNextBowler(max)` | Deque poll; increment overs; addLast if under cap |
| `getCurrentBowler()` | Active bowler |

### `Inning`
| Method | Role |
|--------|------|
| `start(runsToWin)` | `-1` = no chase; else target |
| `getTotalRuns()` | Via batting team |

### `Over`
| Method | Role |
|--------|------|
| `startOver(...)` | Up to 6 legal balls; return true if chase won |

### `Ball`
| Method | Role |
|--------|------|
| `completeBall(...)` | Outcome + strike + notify observers |
| `randomRun()` | Demo scoring |

### `ScoreUpdater` impls
| Class | `update(Ball)` does |
|-------|---------------------|
| `BattingScoreUpdater` | runs, balls, 4s/6s, wicket on batsman |
| `BowlingScoreUpdater` | runs given, wickets, overs, extras on bowler |

### Supporting models
| Entity | Main fields / notes |
|--------|---------------------|
| `Person` | name, age, address |
| `Player` | person, type, battingCard, bowlingCard |
| `Wicket` | type, takenBy, over, ball |
| `BattingScoreCard` | runs, balls, 4s, 6s, wicket |
| `BowlingScoreCard` | overs, runs, wickets, extras |

### Enums
| Enum | Values |
|------|--------|
| `PlayerType` | BATSMAN, BOWLER, WICKETKEEPER, ALLROUNDER, CAPTAIN |
| `BallType` | NORMAL, NOBALL, WIDEBALL |
| `RunType` | ZERO…SIX (+ `getRunValue()`) |
| `WicketType` | BOWLED, CATCH, RUN_OUT, LBW |

---

## 8. Patterns used

| Pattern | Where |
|---------|--------|
| **Strategy** | `MatchType` → T20 / ODI |
| **Observer** | `Ball` → `ScoreUpdater`s |
| **Controller** | Batting / bowling player selection |

---

## 9. One-line story

> **Main** builds teams → **Match** tosses and runs two **Innings** → each **Inning** loops **Overs** using **MatchType** limits and **Controllers** for who bats/bowls → each **Over** creates **Balls** → each **Ball** decides outcome and notifies **Observers** to update per-player **ScoreCards**.
