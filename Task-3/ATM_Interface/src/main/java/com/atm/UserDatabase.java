package com.atm;

import java.util.HashMap;
import java.util.Map;

public class UserDatabase {
    private static Map<String, User> users = new HashMap<>();

    static {
        // Initialize sample users
        Account acc1 = new Account("ACC1234567890", 50000);
        acc1.addTransaction(new Transaction("Deposit", 10000, true));
        acc1.addTransaction(new Transaction("Withdraw", 5000, false));
        users.put("1001", new User("1001", "1234", "Athiresh", acc1));

        Account acc2 = new Account("ACC9876543210", 75000);
        acc2.addTransaction(new Transaction("Deposit", 20000, true));
        acc2.addTransaction(new Transaction("Withdraw", 8000, false));
        users.put("1002", new User("1002", "5678", "Dhanusha", acc2));

        Account acc3 = new Account("ACC5555666677", 100000);
        acc3.addTransaction(new Transaction("Deposit", 50000, true));
        users.put("1003", new User("1003", "9012", "Bhanu", acc3));
    }

    public static User authenticate(String userId, String pin) {
        User user = users.get(userId);
        if (user != null && user.getPin().equals(pin)) {
            return user;
        }
        return null;
    }

    public static User getUser(String userId) {
        return users.get(userId);
    }
}