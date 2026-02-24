package com.clase.papeleria.service;

import java.util.List;
import com.clase.papeleria.model.Category;

public interface CategoryService {
   
    List<Category> obtenerTodas();
    Category crearCategoria(Category categoria);
    Category buscarPorNombre(String nombre);
    
}
