package com.example;

import com.example.config.AppConfig;
import com.example.controller.ProductController;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {

        ApplicationContext context
                = new AnnotationConfigApplicationContext(AppConfig.class);

        ProductController productController
                = context.getBean(ProductController.class);
        productController.createProduct(1,"Laptop", 40000);
        productController.createProduct(2,"Mobile", 20000);
        productController.createProduct(3,"tablet", 10000);
        productController.getAllProducts();
        System.out.println("\n Payment : ");
        productController.doPayment(60000);
    }
}
