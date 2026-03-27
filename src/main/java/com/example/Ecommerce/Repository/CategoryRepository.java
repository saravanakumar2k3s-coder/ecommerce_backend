package com.example.Ecommerce.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Ecommerce.Model.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

}
