package com.clase.papeleria.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.clase.papeleria.model.Product;
import com.clase.papeleria.service.ProductService;

@RestController
@RequestMapping("/api/v1/producto")
@CrossOrigin(origins = "*")
public class ProductController {

    private ProductService productService;

    @GetMapping("/buscarnombre")
    public Product buscarPorNombre(String nombre) {
        return productService.buscarPorNombre(nombre);
    }

    @GetMapping
    public List<Product> obtenerTodos() {
        return productService.obteneProducts();
    }

    @PostMapping
    public Product crearProducto(@RequestBody Product nuevoProduct) {
        return productService.crearProduct(nuevoProduct);
    }

}
