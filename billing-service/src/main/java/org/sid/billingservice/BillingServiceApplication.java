package org.sid.billingservice;

import org.sid.billingservice.Repositories.BillRepository;
import org.sid.billingservice.Repositories.ProductItemRepository;
import org.sid.billingservice.entities.Bill;
import org.sid.billingservice.entities.ProductItem;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@SpringBootApplication
@EnableFeignClients
public class BillingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BillingServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner init(BillRepository  billRepository,
                           ProductItemRepository productItemRepository) {
        return args -> {

            List<Long> customerIds = List.of(1L, 2L, 3L);
            List<Long> productItems = List.of(1L,2L,3L);
            customerIds.forEach(clientId->{
                Bill bill = Bill.builder()
                        .billingDate(new Date())
                        .customerId(clientId)
                        .build();
                Bill savedBill = billRepository.save(bill);
                productItems.forEach(productId->{
                    ProductItem productItem = ProductItem.builder()
                            .bill(savedBill)
                            .productID(productId)
                            .price(100 + Math.random() * 900)
                            .quantity((int) (Math.random() * 10))
                            .build();
                        productItemRepository.save(productItem)  ;
                });


            });
        };
    }
}
