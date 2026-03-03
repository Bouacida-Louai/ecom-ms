package org.sid.billingservice.feign;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.sid.billingservice.model.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "inventory-service")
public interface InventoryServiceRestClient {


    @GetMapping("/products/{id}")
    @CircuitBreaker(name = "inventory-Service", fallbackMethod = "getDefaultProduct")
    Product getProduct(@PathVariable("id") Long id);

    default Product getDefaultProduct( Long id,Exception e){
        e.printStackTrace();
        Product product = new Product();
        product.setId(id);
        product.setName("Default Product");
        product.setPrice(0.0);
        return product;

    }
    
}
