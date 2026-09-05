package Cricbuzz.models;

import java.util.List;
import java.util.Queue;

import Cricbuzz.Controllers.PlayerBattingController;
import Cricbuzz.Controllers.PlayerBowlingController;

public class Team {
    public String teamName;
    public Queue<Player> playing11;
    public List<Player> bench;
    public boolean isWinner;
    public PlayerBattingController battingController;
    public PlayerBowlingController bowlingController;

    public Team(String teamName, Queue<Player> playing11, List<Player> bench, List<Player> bowlers) {
        this.teamName = teamName;
        this.playing11 = playing11;
        this.bench = bench;
        this.battingController = new PlayerBattingController(playing11);
        this.bowlingController = new PlayerBowlingController(bowlers);
    }

    public String getTeamName() {
        return teamName;
    }

    public void chooseNextBatsman() throws Exception {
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
            if (p.bowlingCard.oversDelivered > 0) {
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
