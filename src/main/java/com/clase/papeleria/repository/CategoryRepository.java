package com.clase.papeleria.repository;

import org.springframework.stereotype.Repository;
import com.clase.papeleria.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
	Category findByName(String name);

	

}
