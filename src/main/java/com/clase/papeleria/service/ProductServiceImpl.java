package com.clase.papeleria.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.clase.papeleria.model.Product;
import com.clase.papeleria.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {

    private ProductRepository productRepository;

    @Override
    public List<Product> obteneProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product crearProduct(Product producto) {
  return productRepository.save(producto);
    }

    @Override
    public Product buscarPorNombre(String nombre) {
return productRepository.findByName(nombre);
    }

}
