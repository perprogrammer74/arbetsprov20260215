package com.perprogrammer.microservices.customer.model;

import jakarta.persistence.*;
import lombok.*;
//import com.perprogrammer.microservices.order.util.*;

//import org.springframework.data.annotation.Id;

@Entity
@Table(name = "customer")
@Getter
@Setter
@Builder
@NoArgsConstructor  // Required by JPA
@AllArgsConstructor // Required by @Builder
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID) // Add this line
    private String id;
    private String name;
    private String address;
    private String email;
    private String telephone;
}

/* Not needed as below moved to OrderLineItems class */
    /*
    private String skuCode;
    private BigDecimal price;
    private Integer quantity;

    public String getSkuCode() {
        return skuCode;
    }
    public void setSkuCode(String skuCode) {
        this.skuCode = skuCode;
    }

    public BigDecimal getPrice() {
        return price;
    }
    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }



     */


/**********
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;

@Document(value = "product")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Customer {
    private String id;
    private String name;
    private String description;
    private String skuCode;
    private BigDecimal price;
}
*******/