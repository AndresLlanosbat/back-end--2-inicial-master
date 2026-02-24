package com.clase.papeleria.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.clase.papeleria.model.Category;
import com.clase.papeleria.service.CategoryService;

@RestController // Indica que esta clase es un controlador que manejará peticiones REST
@RequestMapping("/api/v1/categoria") // Mapea todas las peticiones a esta URL base
@CrossOrigin(origins = "*")
public class CategoriaController {
    

    @GetMapping("/buscarnombre")
    public Category buscarPorNombre(String nombre) {
        return categoriaService.buscarPorNombre(nombre);
    }
    @Autowired
    private CategoryService categoriaService;

    @GetMapping
    public List<Category> obtenerTodos(){
        return categoriaService.obtenerTodas();
    }

    @PostMapping
 public Category crearProducto(@RequestBody Category nuevCategoria) {
    return categoriaService.crearCategoria(nuevCategoria);
    }
    
}
