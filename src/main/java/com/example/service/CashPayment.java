package com.example.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

// option 2 . make it @Primary
@Component
@Primary
public class CashPayment implements Payment {

    @Override
    public void pay(double amt) {
        System.out.println("Cash Payment : Rs." + amt  + " done !!!");
    }
}
