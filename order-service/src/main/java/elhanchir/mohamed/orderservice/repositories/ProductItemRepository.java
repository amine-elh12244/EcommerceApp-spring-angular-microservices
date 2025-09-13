package elhanchir.mohamed.orderservice.repositories;

import elhanchir.mohamed.orderservice.entities.ProductItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductItemRepository extends JpaRepository<ProductItem, String> {
}