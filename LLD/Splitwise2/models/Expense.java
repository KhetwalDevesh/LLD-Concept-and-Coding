package Splitwise2.models;

import java.util.ArrayList;
import java.util.List;

import Splitwise2.enums.SplitType;

public class Expense {
    private final String id;
    private final String desc;
    private final double amount;
    private final User paidBy;
    private final SplitType splitType;
    private List<Split> splits;

    public Expense(String id, String desc, double amount, User paidBy, SplitType splitType, List<Split> splits) {
        this.id = id;
        this.desc = desc;
        this.amount = amount;
        this.paidBy = paidBy;
        this.splitType = splitType;
        this.splits = new ArrayList<>(splits);
    }

    public double getAmount() {
        return amount;
    }

    public User getPaidBy() {
        return paidBy;
    }
}
