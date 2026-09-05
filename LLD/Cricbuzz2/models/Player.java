package Cricbuzz2.models;

import Cricbuzz2.enums.PlayerType;
import Cricbuzz2.models.ScoreCard.BattingScoreCard;
import Cricbuzz2.models.ScoreCard.BowlingScoreCard;

public class Player {
    public Person person;
    public PlayerType type;
    public BattingScoreCard battingCard = new BattingScoreCard();
    public BowlingScoreCard bowlingCard = new BowlingScoreCard();

    public Player(Person person, PlayerType type) {
        this.person = person;
        this.type = type;
    }

    public void printBattingScoreCard() {
        System.out.println(
                person.name
                        + " | R: " + battingCard.totalRuns
                        + " | B: " + battingCard.totalBallsPlayed
                        + " | 4s: " + battingCard.totalFours
                        + " | 6s: " + battingCard.totalSixes
                        + " | " + battingCard.wicketDetails != null
                                ? "out by " + battingCard.wicketDetails.takenBy.person.name
                                : "not out");
    }

    public void printBowlingScoreCard() {
        System.out.println(
                person.name
                        + " | O: " + bowlingCard.oversDelivered
                        + " | R: " + bowlingCard.runsGiven
                        + " | W: " + bowlingCard.wicketsTaken);
    }
}
