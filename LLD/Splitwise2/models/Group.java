package Splitwise2.models;

import java.util.ArrayList;
import java.util.List;

public class Group {
    private final String id;
    private final String name;
    private List<Expense> expenses;
    private List<User> members;

    public Group(String id, String name) {
        this.id = id;
        this.name = name;
        this.expenses = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    public void addExpense(Expense expense) {
        this.expenses.add(expense);
    }

    public void addMember(User member) {
        this.members.add(member);
    }

}
