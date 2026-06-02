package com.sistema.inventario.service;

import com.sistema.inventario.model.Product;
import com.sistema.inventario.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    public List<Product> listAll(){
        return repository.findAll();
    }

    public Product keep(Product product){
        return repository.save(product);
    }

    public Product searchById(Long id){
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public void delete(Long id){
        repository.deleteById(id);
    }

    public Product update(Long id, Product productDetails) {
        Product product = searchById(id);
        product.setName(productDetails.getName());
        product.setDescription(productDetails.getDescription());
        product.setPrice(productDetails.getPrice());
        product.setStock(productDetails.getStock());
        return repository.save(product);
    }
}
