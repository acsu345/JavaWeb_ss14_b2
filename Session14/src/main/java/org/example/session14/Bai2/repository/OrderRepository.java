package org.example.session14.Bai2.repository;



import org.example.session14.Bai2.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}