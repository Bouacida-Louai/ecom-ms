package org.sid.billingservice.controller;

import lombok.RequiredArgsConstructor;
import org.sid.billingservice.Repositories.BillRepository;
import org.sid.billingservice.Repositories.ProductItemRepository;
import org.sid.billingservice.entities.Bill;
import org.sid.billingservice.entities.ProductItem;
import org.sid.billingservice.feign.CustomerServiceRestClient;
import org.sid.billingservice.feign.InventoryServiceRestClient;
import org.sid.billingservice.model.Customer;
import org.sid.billingservice.model.Product;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class BillController {

    private final CustomerServiceRestClient customerServiceRestClient;
    private final BillRepository billRepository;
    private final ProductItemRepository productItemRepository;
    private final InventoryServiceRestClient inventoryServiceRestClient;



    @GetMapping("/bills/{id}")
    public Bill getBillById(@PathVariable Long id){
        Bill bill = billRepository.findById(id).orElseThrow(() -> new RuntimeException("Bill not found"));

        Customer customer = customerServiceRestClient.getCustomer(bill.getCustomerId());
        bill.getProductItems().forEach(productItem -> {
            productItem.setProduct(inventoryServiceRestClient.getProduct(productItem.getId()));
        });
        bill.setCustomer(customer);
        return bill;
    }
}
