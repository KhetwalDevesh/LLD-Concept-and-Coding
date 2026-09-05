package Cricbuzz2.observers;

import Cricbuzz2.enums.RunType;
import Cricbuzz2.models.Ball;

public class BattingScoreUpdater implements ScoreUpdater {
    @Override
    public void update(Ball ball) {
        int run = ball.runType.getValue();
        if (ball.runType == RunType.FOUR) {
            ball.playedBy.battingCard.totalFours++;
        }
        if (ball.runType == RunType.SIX) {
            ball.playedBy.battingCard.totalSixes++;
        }
        ball.playedBy.battingCard.totalRuns += run;
        ball.playedBy.battingCard.totalBallsPlayed++;
        if (ball.wicketDetails != null) {
            ball.playedBy.battingCard.wicketDetails = ball.wicketDetails;
        }
    }
}
