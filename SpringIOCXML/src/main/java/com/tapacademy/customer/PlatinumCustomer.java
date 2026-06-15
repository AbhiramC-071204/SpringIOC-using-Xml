package com.tapacademy.customer;

public class PlatinumCustomer implements Customer {

    @Override
    public String getMembershipType() {
        return "Platinum Customer";
    }
}