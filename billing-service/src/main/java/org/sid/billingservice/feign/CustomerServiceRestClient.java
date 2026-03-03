package org.sid.billingservice.feign;


import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.sid.billingservice.config.FeignHalConfig;
import org.sid.billingservice.model.Customer;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "customer-service", url = "http://localhost:8082"
,configuration = FeignHalConfig.class
)

public interface CustomerServiceRestClient {

    @GetMapping("/test/customers/{id}")
    @CircuitBreaker(name = "customer-Service", fallbackMethod = "getDefaultCustomer")
    Customer getCustomer(@PathVariable Long id);

    default  Customer getDefaultCustomer(Long id,Exception e){

        e.printStackTrace();
        Customer customer = new Customer();
        customer.setId(id);
        customer.setName("Default Customer");
        customer.setEmail("DefaultCustomer@gmail.com");
        return customer;
        }

}
