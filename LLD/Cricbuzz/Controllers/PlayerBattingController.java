package Cricbuzz.Controllers;

import java.util.LinkedList;
import java.util.Queue;

import Cricbuzz.models.Player;

public class PlayerBattingController {
    private final Queue<Player> yetToPlay = new LinkedList<>();
    private Player striker;
    private Player nonStriker;

    public PlayerBattingController(Queue<Player> playing11) {
        yetToPlay.addAll(playing11);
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
        striker = p;
    }

    public void setNonStriker(Player p) {
        nonStriker = p;
    }
}
