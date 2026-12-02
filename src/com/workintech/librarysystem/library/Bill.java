package com.workintech.librarysystem.library;

import java.time.LocalDate;

public class Bill {
    private final double amount;
    private final LocalDate issueDate;

    public Bill(double amount) {
        this.amount = amount;
        this.issueDate = LocalDate.now();
    }

    public double getAmount() { return amount; }
    public LocalDate getIssueDate() { return issueDate; }
}
