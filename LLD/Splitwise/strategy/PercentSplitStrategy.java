package Splitwise.strategy;

import java.util.List;

import Splitwise.models.Split;

public class PercentSplitStrategy implements SplitStrategy {
    public void validateAndSplit(double totalAmount, List<Split> splits) {
        double percent = 0;
        for (Split s : splits) {
            percent += s.getAmount(); // holds % first
        }
        if (Math.abs(percent - 100) > 0.01) {
            throw new IllegalArgumentException("Total percent must be 100");
        }
        for (Split s : splits) {
            double p = s.getAmount();
            s.setAmount(Math.round(totalAmount * p) / 100.0);
        }
    }
}
