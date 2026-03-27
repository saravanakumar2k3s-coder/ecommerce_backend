package com.example.Ecommerce.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Ecommerce.Model.CartItem;

@Repository 
public interface CartItemRepository extends JpaRepository<CartItem, Long>{

}
