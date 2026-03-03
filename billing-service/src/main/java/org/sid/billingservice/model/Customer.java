package org.sid.billingservice.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;
@JsonIgnoreProperties(ignoreUnknown = true)
@Getter@Setter@NoArgsConstructor@AllArgsConstructor@Builder
public class Customer {

    private Long id;
    private String name;
    private String email;

}
