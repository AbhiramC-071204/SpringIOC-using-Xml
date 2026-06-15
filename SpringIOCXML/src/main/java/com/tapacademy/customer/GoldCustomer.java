package com.tapacademy.customer;

public class GoldCustomer implements Customer {

    @Override
    public String getMembershipType() {
        return "Gold Customer";
    }
}