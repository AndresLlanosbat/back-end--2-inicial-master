package com.clase.papeleria.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.clase.papeleria.model.Category;
import com.clase.papeleria.repository.CategoryRepository;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public Category buscarPorNombre(String nombre) {
        return categoryRepository.findByName(nombre);
    }
    @Override
    public List<Category> obtenerTodas() {
        return categoryRepository.findAll();
    }

    @Override
    public Category crearCategoria(Category categoria) {
        return categoryRepository.save(categoria);
    }




    
}
