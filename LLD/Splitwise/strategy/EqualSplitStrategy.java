package Splitwise.strategy;

import java.util.List;

import Splitwise.models.Split;

public class EqualSplitStrategy implements SplitStrategy {
    public void validateAndSplit(double totalAmount, List<Split> splits) {
        if (splits.isEmpty()) {
            throw new IllegalArgumentException("No users");
        }
        double share = Math.round((totalAmount / splits.size()) * 100.0) / 100.0;
        for (Split s : splits) {
            s.setAmount(share);
        }
    }
}
