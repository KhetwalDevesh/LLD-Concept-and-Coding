package Cricbuzz2.models.MatchTypes;

public class ODIMatch implements MatchType {
    public int noOfOvers() {
        return 50;
    }

    public int maxOverCountBowlers() {
        return 10;
    }
}
