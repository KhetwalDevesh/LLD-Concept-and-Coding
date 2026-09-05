package Splitwise.services;

import java.util.HashMap;
import java.util.Map;

import Splitwise.models.User;

public class BalanceSheet {
    // sheet[from][to] = from owes to
    private final Map<String, Map<String, Double>> sheet = new HashMap<>();

    public void updateBalance(User paidBy, User owes, double amount) {
        if (paidBy.getId().equals(owes.getId()) || amount == 0) {
            return;
        }
        String from = owes.getId();
        String to = paidBy.getId();
        sheet.putIfAbsent(from, new HashMap<>());
        sheet.putIfAbsent(to, new HashMap<>());
        double forward = sheet.get(from).getOrDefault(to, 0.0) + amount;
        double backward = sheet.get(to).getOrDefault(from, 0.0);
        if (backward > 0) {
            if (forward >= backward) {
                sheet.get(to).put(from, 0.0);
                sheet.get(from).put(to, round2(forward - backward));
            } else {
                sheet.get(to).put(from, round2(backward - forward));
                sheet.get(from).put(to, 0.0);
            }
        } else {
            sheet.get(from).put(to, round2(forward));
        }
    }

    public void showBalances(Map<String, User> users) {
        boolean any = false;
        for (String fromId : sheet.keySet()) {
            for (var e : sheet.get(fromId).entrySet()) {
                if (e.getValue() > 0.009) {
                    any = true;
                    System.out.println(users.get(fromId).getName() + " owes " + users.get(e.getKey()).getName() + " : "
                            + e.getValue());
                }
            }
        }
        if (!any) {
            System.out.println("All settled up!");
        }
    }

    private double round2(double v) {
        return Math.round(v * 100.0) / 100.0;
    }

}
