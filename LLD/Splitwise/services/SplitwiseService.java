package Splitwise.services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import Splitwise.enums.SplitType;
import Splitwise.models.Expense;
import Splitwise.models.Group;
import Splitwise.models.Split;
import Splitwise.models.User;
import Splitwise.strategy.SplitStrategyFactory;

public class SplitwiseService {
    private final Map<String, User> users = new HashMap<>();
    private final Map<String, Group> groups = new HashMap<>();
    private final BalanceSheet balanceSheet = new BalanceSheet();

    public User registerUser(String name, String email) {
        String id = UUID.randomUUID().toString().substring(0, 8);
        User u = new User(id, name, email);
        users.put(id, u);
        return u;
    }

    public Group createGroup(String name, List<User> members) {
        String id = UUID.randomUUID().toString().substring(0, 8);
        Group g = new Group(id, name);
        members.forEach(g::addMember);
        groups.put(id, g);
        return g;
    }

    public Expense addExpense(String desc, double amount, User paidBy, SplitType type, List<Split> splits,
            Group group) {
        SplitStrategyFactory.getStrategy(type).validateAndSplit(amount, splits);
        Expense expense = new Expense(UUID.randomUUID().toString().substring(0, 8), desc, amount, paidBy, type, splits);
        if (group != null) {
            group.addExpense(expense);
        }
        for (Split s : splits) {
            balanceSheet.updateBalance(paidBy, s.getUser(), s.getAmount());
        }
        System.out.println("Expense: " + desc + " | " + amount + " by " + paidBy.getName());
        return expense;
    }

    public void showBalances() {
        System.out.println("\n===== Balances =====");
        balanceSheet.showBalances(users);
    }
}
