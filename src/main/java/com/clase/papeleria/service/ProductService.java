package com.clase.papeleria.service;

import java.util.List;

import com.clase.papeleria.model.Product;

public interface ProductService {
    List<Product> obteneProducts();

    Product crearProduct(Product producto);

    Product buscarPorNombre(String nombre);

}
