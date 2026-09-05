package Splitwise;

import java.util.Arrays;

import Splitwise.enums.SplitType;
import Splitwise.models.Group;
import Splitwise.models.Split;
import Splitwise.models.User;
import Splitwise.services.SplitwiseService;

public class SplitwiseDemo {
    public static void main(String[] args) {
        SplitwiseService app = new SplitwiseService();
        User u1 = app.registerUser("Alice", "a@mail.com");
        User u2 = app.registerUser("Bob", "b@mail.com");
        User u3 = app.registerUser("Charlie", "c@mail.com");
        Group trip = app.createGroup("Goa", Arrays.asList(u1, u2, u3));

        app.addExpense("Hotel", 3000, u1, SplitType.EQUAL, Arrays.asList(new Split(u1), new Split(u2), new Split(u3)),
                trip);
        app.showBalances();
        System.out.println();
        app.addExpense("Food", 1000, u2, SplitType.EXACT,
                Arrays.asList(new Split(u1, 200), new Split(u2, 300), new Split(u3, 500)), trip);
        app.showBalances();
        System.out.println();
        app.addExpense("Cab", 2000, u3, SplitType.PERCENT,
                Arrays.asList(new Split(u1, 40), new Split(u2, 20), new Split(u3, 40)), trip);
        app.showBalances();
    }
}
