
package com.banking;

import java.time.LocalDateTime;

public class Transaction {

    private int transactionId;
    private int accountId;
    private double amount;
    private String merchant;
    private LocalDateTime postingDate;

    public Transaction(int transactionId, int accountId,
                       double amount, String merchant,
                       LocalDateTime postingDate) {

        this.transactionId = transactionId;
        this.accountId = accountId;
        this.amount = amount;
        this.merchant = merchant;
        this.postingDate = postingDate;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public int getAccountId() {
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

    @Override
    public String toString() {
        return "Transaction ID: " + transactionId
                + ", Account ID: " + accountId
                + ", Amount: " + amount
                + ", Merchant: " + merchant
                + ", Posting Date: " + postingDate;
    }
}
