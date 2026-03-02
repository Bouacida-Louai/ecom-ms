package org.sid.customerservice;

import org.sid.customerservice.entities.Customer;
import org.sid.customerservice.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);

    }

    @Bean
    CommandLineRunner init(CustomerRepository customerRepository) {
    return args -> {

        List.of("Hassan", "Yassine", "Adnane").forEach(name -> {
            Customer customer = Customer.builder()
                    .name(name)
                    .email(name + "@gmail.com")
                    .build();
            customerRepository.save(customer);
        });

    };
    }

}





