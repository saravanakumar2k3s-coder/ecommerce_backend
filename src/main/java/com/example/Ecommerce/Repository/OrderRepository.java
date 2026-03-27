package com.example.Ecommerce.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Ecommerce.Model.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

}
