package org.sid.billingservice.entities;

import jakarta.persistence.*;
import lombok.*;
import org.sid.billingservice.model.Product;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class ProductItem {
    @Id@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long productID;
    private  int quantity;
    private  double price;
    @ManyToOne
    private  Bill bill;
    @Transient
    private Product  product;

}
