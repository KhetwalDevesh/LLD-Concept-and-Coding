package Splitwise.strategy;

import java.util.List;

import Splitwise.models.Split;

public interface SplitStrategy {
    void validateAndSplit(double totalAmount, List<Split> splits);
}
