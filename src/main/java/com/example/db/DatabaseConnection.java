package com.example.db;

import java.util.HashMap;
import java.util.Map;

public class DatabaseConnection {

    private Map<Integer, Object[]> products ;

  //  private Map<Integer, Object[]> db = new HashMap<>();

    public void init(){
        products = new HashMap<>();
        System.out.println("DB connection simulated");
    }

    // get the products
    public Map<Integer, Object[]> getProducts(){
        return products;
    }

    public void addProduct(int id, String product, double price){
        products.put(id, new Object[]{product, price});
    }

    public void cleanUp(){
        System.out.println("DB Diconnected ");
    }

}
