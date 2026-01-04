package org.example.example_springboot_ecom01.repo;

import org.example.example_springboot_ecom01.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface Order_Repo extends JpaRepository<Order, Integer> {
    Optional<Order> findByOrderId(String orderId);
}
