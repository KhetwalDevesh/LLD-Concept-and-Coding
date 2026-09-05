package Splitwise.strategy;

import java.util.List;

import Splitwise.models.Split;

public class ExactSplitStrategy implements SplitStrategy {
    public void validateAndSplit(double totalAmount, List<Split> splits) {
        double sum = 0;
        for (Split s : splits) {
            sum += s.getAmount();
        }
        sum = Math.round(sum * 100.0) / 100.0;
        if (Math.abs(sum - totalAmount) > 0.01) {
            throw new IllegalArgumentException("Exact sum != total");
        }
    }
}
