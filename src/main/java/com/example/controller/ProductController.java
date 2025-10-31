package com.example.controller;

import com.example.service.OnlinePayment;
import com.example.service.Payment;
import com.example.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

import java.util.List;

@Component
public class ProductController {

        private ProductService productService;
        public Payment payment;

    @Autowired
    public ProductController( Payment payment, ProductService productService) {
        this.productService = productService;
        this.payment = payment;
    }

     /* option 2: make use of @Qualifier("onlinePayment")
     @Autowired
    public ProductController(@Qualifier("onlinePayment") Payment payment, ProductService productService) {
        this.productService = productService;
        this.payment = payment;
    }*/

    public void createProduct( int id, String product, double price ){
        productService.addProduct(id, product, price);
        System.out.println("Product added Successfully : " + product +" with cost Rs." + price);
    }

    public void getAllProducts(){
        System.out.println("All products List : " );
        productService.getAllProducts();

    }

    public void doPayment(double amt) {
        payment.pay(amt);
    }

}
