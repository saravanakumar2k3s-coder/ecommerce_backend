package com.example.Ecommerce.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Ecommerce.Model.Category;
import com.example.Ecommerce.Repository.CategoryRepository;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/Ecommerce/api/category")
public class CategoryController {
	@Autowired
	CategoryRepository categoryRepository; 
	
	 @GetMapping("/")
	    public List<Category> getProducts(){
	         return categoryRepository.findAll();
	    }
}
