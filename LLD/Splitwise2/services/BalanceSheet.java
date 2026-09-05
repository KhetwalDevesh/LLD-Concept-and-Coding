package Splitwise2.services;

import java.util.HashMap;
import java.util.Map;

import Splitwise2.models.User;

public class BalanceSheet {
    private final Map<String, Map<String, Double>> sheet = new HashMap<>();

    void updateBalance(double amount, User paidBy, User owes) {
        if (paidBy.equals(owes)) {
            return;
        }
        String from = owes.getId();
        String to = paidBy.getId();
        sheet.putIfAbsent(from, new HashMap<>());
        sheet.putIfAbsent(to, new HashMap<>());
        Double forward = sheet.get(from).getOrDefault(to, 0.0) + amount;
        Double backward = sheet.get(to).getOrDefault(from, 0.0);
        if (forward >= backward) {
            sheet.get(to).put(from, 0.0);
            sheet.get(from).put(to, round2(forward - backward));
        } else {
            sheet.get(to).put(from, round2(backward - forward));
            sheet.get(from).put(to, 0.0);
        }
    }

    void showBalances(Map<String, User> users) {
        System.out.println("\n====================== BALANCE ======================");
        for (String fromId : sheet.keySet()) {
            for (var entity : sheet.get(fromId).entrySet()) {
                System.out.println(users.get(fromId).getName() + " owes " + users.get(entity.getKey()).getName() + " : "
                        + entity.getValue());
            }
        }
    }

    Double round2(Double val) {
        return Math.round(val * 100) / 100.0;
    }

}
