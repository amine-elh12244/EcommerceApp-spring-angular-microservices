package elhanchir.mohamed.customerthymleaffrontapp;

import elhanchir.mohamed.customerthymleaffrontapp.entites.Customer;
import elhanchir.mohamed.customerthymleaffrontapp.repositories.CustomerRepository;
import elhanchir.mohamed.customerthymleaffrontapp.security.EnvLoader;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CustomerThymleafFrontAppApplication {

    @Value("${spring.security.oauth2.client.registration.google.client-id}")
    private String clientID;

    public static void main(String[] args) {
        EnvLoader.loadEnv("./customer-thymleaf-front-app");
        SpringApplication.run(CustomerThymleafFrontAppApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(CustomerRepository customerRepository){
        return args -> {
            System.out.println("Google Client ID: " + clientID);
            customerRepository.save(Customer.builder().name("Mohamed").email("med@gmail.com").build());
            customerRepository.save(Customer.builder().name("Imane").email("imane@gmail.com").build());
            customerRepository.save(Customer.builder().name("Asmaa").email("asmaa@gmail.com").build());
        };
    }
}
