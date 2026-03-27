package com.example.Ecommerce.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Ecommerce.Model.CartItem;
import com.example.Ecommerce.Repository.CartItemRepository;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "http://localhost:3000")
public class CartController {

	    @Autowired
	    private CartItemRepository cartitemRepository;

	    @PostMapping("/add")
	    public CartItem addToCart(@RequestBody CartItem cart) {
	        return cartitemRepository.save(cart);
	    }

	    @GetMapping
	    public List<CartItem> getCartItems() {
	        return cartitemRepository.findAll();
	    }
	}


