package Cricbuzz.models;

import java.util.ArrayList;
import java.util.List;

import Cricbuzz.enums.BallType;

public class Over {
    public int overNumber;
    public Player bowledBy;
    public List<Ball> balls = new ArrayList<>();
    public int extraBallsCount;

    public Over(int overNumber, Player bowler) {
        this.overNumber = overNumber;
        this.bowledBy = bowler;
    }

    public boolean startOver(Team batting, Team bowling, int runsToWin) throws Exception {
        int ballCount = 1;
        while (ballCount <= 6) {
            Ball ball = new Ball(ballCount);
            ball.completeBall(batting, bowling, this);
            if (ball.ballType == BallType.NORMAL) {
                balls.add(ball);
                ballCount++;
                if (ball.wicketDetails != null) {
                    batting.chooseNextBatsman();
                }
                if (runsToWin != -1 && batting.getTotalRuns() >= runsToWin) {
                    batting.isWinner = true;
                    return true;
                }
            } else {
                extraBallsCount++;
            }
        }
        return false;
    }
}
