package com.tapacademy.app;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.tapacademy.customer.Customer;
public class App {

    public static void main(String[] args) {

        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        Customer goldCustomer =
                (Customer) context.getBean("gold");

        Customer platinumCustomer =
                (Customer) context.getBean("platinum");

        System.out.println("Gold Customer : "
                + goldCustomer.getMembershipType());

        System.out.println("Platinum Customer : "
                + platinumCustomer.getMembershipType());

        context.close();
    }
}