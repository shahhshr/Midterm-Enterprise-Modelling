package com.shreyashah.webflux.model;

import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "checking_accounts")
public class Checking extends Account {

    private double insufficientFundFee;
    private String processingCheck;

    public Checking() {
        super();
    }

    public Checking(String id, String accountHolder, double balance,
                    double insufficientFundFee, String processingCheck) {
        super(id, accountHolder, balance);
        this.insufficientFundFee = insufficientFundFee;
        this.processingCheck = processingCheck;
    }

    public double getInsufficientFundFee() {
        return insufficientFundFee;
    }

    public void setInsufficientFundFee(double insufficientFundFee) {
        this.insufficientFundFee = insufficientFundFee;
    }

    public String getProcessingCheck() {
        return processingCheck;
    }

    public void setProcessingCheck(String processingCheck) {
        this.processingCheck = processingCheck;
    }
}