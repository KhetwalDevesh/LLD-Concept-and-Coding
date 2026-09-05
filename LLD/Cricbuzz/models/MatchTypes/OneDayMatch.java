package Cricbuzz.models.MatchTypes;

public class OneDayMatch implements MatchType {
    public int noOfOvers() {
        return 50;
    }

    public int maxOverCountBowlers() {
        return 10;
    }
}
