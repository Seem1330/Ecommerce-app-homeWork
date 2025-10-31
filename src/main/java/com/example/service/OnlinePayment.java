package com.example.service;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
public class OnlinePayment implements Payment{
    @Override
    public void pay(double amt) {
        System.out.println("Online payment with UPI: Rs." + amt + " done!!!");
    }
}
