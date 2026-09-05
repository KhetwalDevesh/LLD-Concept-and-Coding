package Splitwise2.strategy;

import java.util.List;

import Splitwise2.models.Split;

public class EqualSplitStrategy implements SplitStrategy {
    public void validateAndSplit(double amount, List<Split> splits) {
        if (splits.isEmpty()) {
            throw new IllegalArgumentException("No users");
        }
        double share = Math.round((amount / splits.size()) * 100.0) / 100.0;
        for (Split s : splits) {
            s.setAmount(share);
        }
    }
}
