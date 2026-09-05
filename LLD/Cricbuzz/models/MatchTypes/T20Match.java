package Cricbuzz.models.MatchTypes;

public class T20Match implements MatchType {
    public int noOfOvers() {
        return 20;
    }

    public int maxOverCountBowlers() {
        return 4;
    }
}
