package com.atm;

public class User {

	private String userId;
    private String pin;
    private String name;
    private Account account;

    public User(String userId, String pin, String name, Account account) {
        this.userId = userId;
        this.pin = pin;
        this.name = name;
        this.account = account;
    }

    public String getUserId() { return userId; }
    public String getPin() { return pin; }
    public String getName() { return name; }
    public Account getAccount() { return account; }
}
