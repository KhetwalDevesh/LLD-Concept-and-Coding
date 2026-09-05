package Cricbuzz2.models;

import java.util.List;
import java.util.Queue;

import Cricbuzz2.controllers.PlayerBattingController;
import Cricbuzz2.controllers.PlayerBowlingController;
import Cricbuzz2.enums.PlayerType;

public class Team {
    private final String name;
    private Queue<Player> playing11;
    public boolean isWinner;
    public PlayerBattingController battingController;
    public PlayerBowlingController bowlingController;

    public Team(String name, Queue<Player> playing11, List<Player> bowlers) {
        this.name = name;
        this.playing11 = playing11;
        this.isWinner = false;
        this.battingController = new PlayerBattingController(playing11);
        this.bowlingController = new PlayerBowlingController(bowlers);
    }

    public String getTeamName() {
        return name;
    }

    public void nextBatsman() throws Exception {
        battingController.getNextPlayer();
    }

    public void nextBowler(int max) {
        bowlingController.getNextBowler(max);
    }

    public Player getStriker() {
        return battingController.getStriker();
    }

    public Player getNonStriker() {
        return battingController.getNonStriker();
    }

    public void setStriker(Player p) {
        battingController.setStriker(p);
    }

    public void setNonStriker(Player p) {
        battingController.setNonStriker(p);
    }

    public Player getCurrentBowler() {
        return bowlingController.getCurrentBowler();
    }

    public void printBattingScoreCard() {
        for (Player p : playing11) {
            p.printBattingScoreCard();
        }
    }

    public void printBowlingScoreCard() {
        for (Player p : playing11) {
            if (p.type == PlayerType.BOWLER || p.type == PlayerType.ALLROUNDER) {
                p.printBowlingScoreCard();
            }
        }
    }

    public int getTotalRuns() {
        int sum = 0;
        for (Player p : playing11) {
            sum += p.battingCard.totalRuns;
        }
        return sum;
    }
}
