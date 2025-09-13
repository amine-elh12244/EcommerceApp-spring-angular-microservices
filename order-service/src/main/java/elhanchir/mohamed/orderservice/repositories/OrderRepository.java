package elhanchir.mohamed.orderservice.repositories;

import elhanchir.mohamed.orderservice.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, String> {
}