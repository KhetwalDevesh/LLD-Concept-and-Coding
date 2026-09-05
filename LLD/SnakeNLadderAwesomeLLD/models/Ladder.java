package SnakeNLadderAwesomeLLD.models;

public class Ladder extends BoardEntity {
    public Ladder(int start, int end){
        super(start, end);
        if(start>=end){
            throw new IllegalArgumentException("Snake top must be at a higher position than its bottom");
        }
    }
}
