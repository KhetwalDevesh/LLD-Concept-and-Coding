package Cricbuzz.models;

import Cricbuzz.enums.PlayerType;
import Cricbuzz.models.ScoreCard.BattingScoreCard;
import Cricbuzz.models.ScoreCard.BowlingScoreCard;

public class Player {
    public Person person;
    public PlayerType playerType;
    public BattingScoreCard battingCard = new BattingScoreCard();
    public BowlingScoreCard bowlingCard = new BowlingScoreCard();

    public Player(Person person, PlayerType playerType) {
        this.person = person;
        this.playerType = playerType;
    }

    public void printBattingScoreCard() {
        System.out.println(person.name
                + " | R:" + battingCard.totalRuns
                + " B:" + battingCard.totalBallsPlayed
                + " 4s:" + battingCard.totalFours
                + " 6s:" + battingCard.totalSixes
                + " | " + (battingCard.wicketDetails != null
                        ? "out by " + battingCard.wicketDetails.takenBy.person.name
                        : "not out"));
    }

    public void printBowlingScoreCard() {
        System.out.println(person.name
                + " | O:" + bowlingCard.oversDelivered
                + " R:" + bowlingCard.runsGiven
                + " W:" + bowlingCard.wicketsTaken);
    }
}
