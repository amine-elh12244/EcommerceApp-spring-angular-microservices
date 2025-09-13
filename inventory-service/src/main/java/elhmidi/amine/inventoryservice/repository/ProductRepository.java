package elhmidi.amine.inventoryservice.repository;


import elhmidi.amine.inventoryservice.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProductRepository extends JpaRepository<Product,String> {
}
