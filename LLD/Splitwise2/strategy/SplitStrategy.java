package Splitwise2.strategy;

import java.util.List;

import Splitwise2.models.Split;

public interface SplitStrategy {
    void validateAndSplit(double amount, List<Split> splits);
}
