package com.devops.ordermanagement.service;

import com.devops.ordermanagement.entity.Product;
import java.util.List;

public interface ProductService {
    Product createProduct(Product product);
    List<Product> getAllProducts();
}