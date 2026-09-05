package Cricbuzz2.models;

import java.util.ArrayList;
import java.util.List;

import Cricbuzz2.enums.BallType;
import Cricbuzz2.enums.RunType;
import Cricbuzz2.enums.WicketType;
import Cricbuzz2.observers.BattingScoreUpdater;
import Cricbuzz2.observers.BowlingScoreUpdater;
import Cricbuzz2.observers.ScoreUpdater;

public class Ball {
    public int ballNumber;
    public BallType ballType;
    public RunType runType;
    public Player playedBy;
    public Player bowledBy;
    public Wicket wicketDetails;
    public List<ScoreUpdater> updaters = new ArrayList<>();

    public Ball(int ballNumber) {
        this.ballNumber = ballNumber;
        updaters.add(new BattingScoreUpdater());
        updaters.add(new BowlingScoreUpdater());
    }

    public void completeBall(Team batting, Team bowling, Over over) {
        playedBy = batting.getStriker();
        bowledBy = over.bowledBy;
        ballType = BallType.NORMAL;
        if (Math.random() < 0.2) { // demo: random wicket
            runType = RunType.ZERO;
            wicketDetails = new Wicket(WicketType.BOWLED, bowling.getCurrentBowler(), over, this);
            batting.setStriker(null);
        } else {
            runType = randomRun();
            if (runType == RunType.ONE || runType == RunType.THREE) {
                Player t = batting.getStriker();
                batting.setStriker(batting.getNonStriker());
                batting.setNonStriker(t);
            }
        }
        for (ScoreUpdater u : updaters) {
            u.update(this);
        }
    }

    private RunType randomRun() {
        double v = Math.random();
        if (v < 0.3) {
            return RunType.ZERO;
        }
        if (v < 0.5) {
            return RunType.ONE;
        }
        if (v < 0.65) {
            return RunType.TWO;
        }
        if (v < 0.75) {
            return RunType.THREE;
        }
        if (v < 0.9) {
            return RunType.FOUR;
        }
        return RunType.SIX;
    }
}
