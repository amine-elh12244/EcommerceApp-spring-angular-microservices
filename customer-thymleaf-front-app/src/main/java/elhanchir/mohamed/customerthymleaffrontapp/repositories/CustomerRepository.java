package elhanchir.mohamed.customerthymleaffrontapp.repositories;

import elhanchir.mohamed.customerthymleaffrontapp.entites.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}