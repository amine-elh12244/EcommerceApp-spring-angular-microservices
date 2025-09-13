package elhmidi.amine.customerthymleaffrontapp.repositories;

import elhmidi.amine.customerthymleaffrontapp.entites.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}