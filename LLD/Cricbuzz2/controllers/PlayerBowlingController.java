package Cricbuzz2.controllers;

import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import Cricbuzz2.models.Player;

public class PlayerBowlingController {
    public Deque<Player> bowlers = new LinkedList<>();
    public final Map<Player, Integer> oversCount = new HashMap<>();
    private Player currentBowler;

    public PlayerBowlingController(List<Player> bowlers) {
        for (Player p : bowlers) {
            bowlers.add(p);
            oversCount.put(p, 0);
        }
    }

    public void getNextBowler(int maxOverPerBowler) {
        Player p = bowlers.poll();
        currentBowler = p;
        int done = oversCount.get(p) + 1;
        if (done < maxOverPerBowler) {
            bowlers.addLast(p); // still eligible
        }
    }

    public Player getCurrentBowler() {
        return currentBowler;
    }
}
