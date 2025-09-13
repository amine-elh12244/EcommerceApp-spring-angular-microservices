package elhanchir.mohamed.inventoryservice.repository;


import elhanchir.mohamed.inventoryservice.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProductRepository extends JpaRepository<Product,String> {
}
