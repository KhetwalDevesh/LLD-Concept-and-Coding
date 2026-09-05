package Cricbuzz;

import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import Cricbuzz.enums.PlayerType;
import Cricbuzz.models.Person;
import Cricbuzz.models.Player;
import Cricbuzz.models.Team;
import Cricbuzz.models.MatchTypes.T20Match;

public class Main {
    public static void main(String[] args) {
        Main m = new Main();
        Team india = m.addTeam("India");
        Team pak = m.addTeam("Pakistan");
        new Match(india, pak, new Date(), "Dharamshala", new T20Match()).startMatch();
    }

    private Team addTeam(String name) {
        Queue<Player> xi = new LinkedList<>();
        List<Player> bowlers = new ArrayList<>();
        for (int i = 1; i <= 7; i++) {
            xi.add(player(name + i, PlayerType.BATSMAN));
        }
        Player ar1 = player(name + "8", PlayerType.ALLROUNDER);
        Player ar2 = player(name + "9", PlayerType.ALLROUNDER);
        xi.add(ar1);
        xi.add(ar2);
        bowlers.add(ar1);
        bowlers.add(ar2);
        for (int i = 10; i <= 11; i++) {
            Player b = player(name + i, PlayerType.BOWLER);
            xi.add(b);
            bowlers.add(b);
        }
        return new Team(name, xi, List.of(player(name + "12", PlayerType.BATSMAN)), bowlers);
    }

    private Player player(String n, PlayerType t) {
        Person p = new Person();
        p.name = n;
        p.age = 25;
        return new Player(p, t);
    }
}
