package com.atm;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

	private String type;
    private double amount;
    private String date;
    private boolean isCredit;
    private String recipient;

    public Transaction(String type, double amount, boolean isCredit) {
        this.type = type;
        this.amount = amount;
        this.isCredit = isCredit;
        this.date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }

    public Transaction(String type, double amount, boolean isCredit, String recipient) {
        this(type, amount, isCredit);
        this.recipient = recipient;
    }

    public String getType() { return type; }
    public double getAmount() { return amount; }
    public String getDate() { return date; }
    public boolean isCredit() { return isCredit; }
    public String getRecipient() { return recipient; }
	
}
