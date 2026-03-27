package com.example.Ecommerce.Controller;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Ecommerce.Model.Product;
import com.example.Ecommerce.Repository.ProductRepository;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/Ecommerce/api/products")
public class ProductController {

    @Autowired
    private  ProductRepository productRepository;

    
    
    @GetMapping("")
    public List<Product> getProducts(){
         return productRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public Optional<Product> getProduct(@PathVariable Long id){
    	return productRepository.findById(id);
    }
    
    @PostMapping("")
    public Product addProduct(@RequestBody Product product) {
        return productRepository.save(product);
    }
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id,
                                 @RequestBody Product product) {

        Product existing = productRepository.findById(id).get();
        existing.setName(product.getName());
        existing.setPrice(product.getPrice());
        existing.setQuantity(product.getQuantity());

        return productRepository.save(existing);
    }
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
    	productRepository.deleteById(id);
        return "Product deleted successfully";
    }
    
    
    @GetMapping("/category/{categoryId}")
    public List<Product> getByCategory(@PathVariable Long categoryId) {
        return productRepository.findByCategoryId(categoryId);
    }
    }
