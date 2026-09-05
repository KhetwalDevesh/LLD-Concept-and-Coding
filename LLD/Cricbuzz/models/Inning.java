package Cricbuzz.models;

import java.util.ArrayList;
import java.util.List;

import Cricbuzz.models.MatchTypes.MatchType;

public class Inning {
    Team battingTeam, bowlingTeam;
    MatchType matchType;
    List<Over> overs = new ArrayList<>();

    public Inning(Team batting, Team bowling, MatchType matchType) {
        this.battingTeam = batting;
        this.bowlingTeam = bowling;
        this.matchType = matchType;
    }

    public void start(int runsToWin) {
        try {
            battingTeam.chooseNextBatsman();
        } catch (Exception e) {
            System.out.println("No batsman");
            return;
        }

        for (int i = 1; i <= matchType.noOfOvers(); i++) {
            bowlingTeam.nextBowler(matchType.maxOverCountBowlers());
            Over over = new Over(i, bowlingTeam.getCurrentBowler());
            overs.add(over);
            try {
                if (over.startOver(battingTeam, bowlingTeam, runsToWin)) {
                    break;
                }
            } catch (Exception e) {
                break; // all out
            }

            // swap strike end of over
            Player s = battingTeam.getStriker();
            battingTeam.setStriker(battingTeam.getNonStriker());
            battingTeam.setNonStriker(s);
        }
    }

    public int getTotalRuns() {
        return battingTeam.getTotalRuns();
    }
}
