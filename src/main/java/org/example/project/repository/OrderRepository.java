package org.example.project.repository;


import org.example.project.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order,Long> {
    Optional<Order> findById(Long id);
    void create(Order order);
    void update(Order order);
    void delete(Long id);
    void assignToUserById(@Param("orderId") Long orderId, @Param("userId") Long userId);
}
