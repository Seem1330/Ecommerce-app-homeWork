package com.example.service;

import com.example.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public void addProduct(int id, String product, double price){
        productRepository.save(id,product, price);
    }

    public void getAllProducts(){
         productRepository.findAll().forEach((id, data) ->
                System.out.println(id + " - " + data[0] + " - Rs." + data[1])
        );
    }


}
