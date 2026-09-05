package Splitwise2;

import java.util.Arrays;
import java.util.List;

import Splitwise2.enums.SplitType;
import Splitwise2.models.Group;
import Splitwise2.models.Split;
import Splitwise2.models.User;
import Splitwise2.services.SplitwiseService;

public class SplitwiseDemo {
    public static void main(String[] args) {
        SplitwiseService app = new SplitwiseService();
        User alice = app.registerUser("Alice", "a@mail.com");
        User bob = app.registerUser("Bob", "b@mail.com");
        User charlie = app.registerUser("Charlie", "c@mail.com");

        Group goaTrip = app.createGroup("Goa Trip");

        app.addExpense("Room expense", 3000, alice, SplitType.EQUAL,
                Arrays.asList(new Split(alice), new Split(bob), new Split(charlie)), goaTrip);
        app.showBalances();
        app.addExpense("Food", 1000, bob, SplitType.EXACT,
                Arrays.asList(new Split(alice, 500), new Split(bob, 300), new Split(charlie, 200)), goaTrip);
        app.showBalances();
        app.addExpense("Travel", 2000, charlie, SplitType.PERCENT,
                Arrays.asList(new Split(alice, 40), new Split(bob, 20), new Split(charlie, 40)), goaTrip);
        app.showBalances();
    }
}
