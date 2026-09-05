package Cricbuzz.Controllers;

import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import Cricbuzz.models.Player;

public class PlayerBowlingController {
    private final Deque<Player> bowlers = new LinkedList<>();
    private final Map<Player, Integer> oversCount = new HashMap<>();
    private Player currentBowler;

    public PlayerBowlingController(List<Player> bowlerList) {
        for (Player p : bowlerList) {
            bowlerList.add(p);
            oversCount.put(p, 0);
        }
    }

    public void getNextBowler(int maxOverPerBowler) {
        Player p = bowlers.poll();
        currentBowler = p;
        int done = oversCount.get(p) + 1;
        oversCount.put(p, done);
        if (done < maxOverPerBowler) {
            bowlers.addLast(p); // still eligible
        }
    }

    public Player getCurrentBowler() {
        return currentBowler;
    }
}
