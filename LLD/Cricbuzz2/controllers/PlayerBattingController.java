package Cricbuzz2.controllers;

import java.util.Queue;

import Cricbuzz2.models.Player;

public class PlayerBattingController {
    public Queue<Player> yetToPlay;
    public Player striker;
    public Player nonStriker;

    public PlayerBattingController(Queue<Player> players) {
        yetToPlay = players;
    }

    public void getNextPlayer() throws Exception {
        if (yetToPlay.isEmpty()) {
            throw new Exception("All out");
        }
        if (striker == null) {
            striker = yetToPlay.poll();
        }
        if (nonStriker == null) {
            nonStriker = yetToPlay.poll();
        }
    }

    public Player getStriker() {
        return striker;
    }

    public Player getNonStriker() {
        return nonStriker;
    }

    public void setStriker(Player p) {
        this.striker = p;
    }

    public void setNonStriker(Player p) {
        this.nonStriker = p;
    }
}
