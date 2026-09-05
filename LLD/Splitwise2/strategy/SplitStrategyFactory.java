package Splitwise2.strategy;

import Splitwise2.enums.SplitType;

public class SplitStrategyFactory {
    public static SplitStrategy getSplitStrategy(SplitType type) {
        return switch (type) {
            case SplitType.EQUAL -> new EqualSplitStrategy();
            case SplitType.EXACT -> new ExactSplitStrategy();
            case SplitType.PERCENT -> new PercentSplitStrategy();
        };
    }
}
