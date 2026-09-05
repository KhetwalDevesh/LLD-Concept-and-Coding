package Splitwise2.strategy;

import java.util.List;

import Splitwise2.models.Split;

public class PercentSplitStrategy implements SplitStrategy {
    public void validateAndSplit(double amount, List<Split> splits) {
        double total = 0;
        for (Split s : splits) {
            total += s.getAmount();
        }
        total = Math.round(total * 100.0) / 100.0;
        if (Math.abs(total - 100) > 0.01) {
            throw new IllegalArgumentException("Total percent must be 100");
        }
        for (Split s : splits) {
            double p = s.getAmount();
            double share = Math.round(amount * p) / 100.0;
            s.setAmount(share);
        }
    }
}
