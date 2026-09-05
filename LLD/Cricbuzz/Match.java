package Cricbuzz;

import java.util.Date;

import Cricbuzz.models.Inning;
import Cricbuzz.models.Team;
import Cricbuzz.models.MatchTypes.MatchType;

public class Match {
    Team teamA, teamB, tossWinner;
    Date matchDate;
    String venue;
    Inning[] innings = new Inning[2];
    MatchType matchType;

    public Match(Team a, Team b, Date date, String venue, MatchType matchType) {
        this.teamA = a;
        this.teamB = b;
        this.matchDate = date;
        this.venue = venue;
        this.matchType = matchType;
    }

    public void startMatch() {
        tossWinner = Math.random() < 0.5 ? teamA : teamB;
        System.out.println("Toss: " + tossWinner.getTeamName());

        for (int inning = 1; inning <= 2; inning++) {
            Team batting, bowling;
            if (inning == 1) {
                batting = tossWinner;
                bowling = tossWinner == teamA ? teamB : teamA;
                innings[0] = new Inning(batting, bowling, matchType);
                innings[0].start(-1);
            } else {
                bowling = tossWinner;
                batting = tossWinner == teamA ? teamB : teamA;
                innings[1] = new Inning(batting, bowling, matchType);
                innings[1].start(innings[0].getTotalRuns() + 1);
                if (bowling.getTotalRuns() > batting.getTotalRuns()) {
                    bowling.isWinner = true;
                }
                System.out.println("\nINNING " + inning + " total: " + batting.getTotalRuns());
                System.out.println("--- Batting: " + batting.getTeamName());
                batting.printBattingScoreCard();
                System.out.println("--- Bowling: " + bowling.getTeamName());
                bowling.printBowlingScoreCard();
            }
            System.out.println("\nWinner: " + (teamA.isWinner ? teamA.getTeamName() : teamB.getTeamName()));
        }
    }
}
