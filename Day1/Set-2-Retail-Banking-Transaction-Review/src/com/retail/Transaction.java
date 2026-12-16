package com.retail;

import java.time.LocalDateTime;

public class Transaction {
    private int transactionId;
    private String accountId;
    private double amount;
    private String merchant;
    private LocalDateTime postingDate;

    public Transaction(int transactionId, String accountId, double amount,
                       String merchant, LocalDateTime postingDate) {
        this.transactionId = transactionId;
        this.accountId = accountId;
        this.amount = amount;
        this.merchant = merchant;
        this.postingDate = postingDate;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public String getAccountId() {
        return accountId;
    }

    public double getAmount() {
        return amount;
    }

    public String getMerchant() {
        return merchant;
    }

    public LocalDateTime getPostingDate() {
        return postingDate;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return transactionId + " | " + accountId + " | " + amount
                + " | " + merchant + " | " + postingDate;
    }
}