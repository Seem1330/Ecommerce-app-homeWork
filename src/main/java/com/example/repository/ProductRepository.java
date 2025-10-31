package com.example.repository;

import com.example.db.DatabaseConnection;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class ProductRepository {

    private final DatabaseConnection db;

    public ProductRepository(DatabaseConnection db) {
        this.db = db;
    }

 //   private Map<Integer, Product> db = new HashMap<>();

   // public void save(Product p){ db.put(p.getId(), p); }

    public Map<Integer, Object[]> findAll() {
        return db.getProducts();
    }

    public void save(int id, String product, double price) {
        db.addProduct(id, product,price);
    }

//    private Map<Integer, Object[]> db = new HashMap<>();
//
//
//    public Map<Integer, Object[]> findAll() {
//        return db;
//    }
//
//    public void save(int id, String product, double price) {
//        db.put(id, new Object[]{product,price});
//    }
}
