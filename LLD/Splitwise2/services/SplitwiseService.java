package Splitwise2.services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import Splitwise2.enums.SplitType;
import Splitwise2.models.Expense;
import Splitwise2.models.Group;
import Splitwise2.models.Split;
import Splitwise2.models.User;
import Splitwise2.strategy.SplitStrategyFactory;

public class SplitwiseService {
    private Map<String, Group> groups;
    private BalanceSheet sheet;
    private Map<String, User> users;

    public SplitwiseService() {
        this.groups = new HashMap<>();
        this.sheet = new BalanceSheet();
        this.users = new HashMap<>();
    }

    public User registerUser(String name, String email) {
        String userId = UUID.randomUUID().toString().substring(0, 8);
        User user = new User(userId, name, email);
        users.put(userId, user);
        return user;
    }

    public Group createGroup(String name) {
        String id = UUID.randomUUID().toString().substring(0, 8);
        Group g = new Group(id, name);
        groups.put(id, g);
        return g;
    }

    public Expense addExpense(String desc, double amount, User paidBy, SplitType type, List<Split> splits,
            Group group) {
        String id = UUID.randomUUID().toString().substring(0, 8);
        SplitStrategyFactory.getSplitStrategy(type).validateAndSplit(amount, splits);
        Expense expense = new Expense(id, desc, amount, paidBy, type, splits);
        if (group != null) {
            group.addExpense(expense);
        }
        for (Split s : splits) {
            sheet.updateBalance(s.getAmount(), paidBy, s.getUser());
        }
        System.out.println("\nExpense: " + desc + " | " + amount + " by " + paidBy.getName());
        return expense;
    }

    public void showBalances() {
        sheet.showBalances(users);
    }

}
