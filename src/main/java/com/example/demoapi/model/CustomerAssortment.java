package com.example.demoapi.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;


@Entity
@Table(name = "customer_assortment", uniqueConstraints = {
    @UniqueConstraint(name = "uq_customer_product",columnNames = {"customer_number", "product_number"})
    }
)
public class CustomerAssortment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "customer_number", nullable = false)
    private String customerNumber;

    @Column(name = "product_number", nullable = false)
    private String productNumber;

    public CustomerAssortment() {
    }

    public CustomerAssortment(String customerNumber, String productNumber) {
        this.customerNumber = customerNumber;
        this.productNumber = productNumber;
    }

    public String getCustomerNumber() {
        return customerNumber;
    }

    public void setCustomerNumber(String customerNumber) {
        this.customerNumber = customerNumber;
    }

    public String getProductNumber() {
        return productNumber;
    }

    public void setProductNumber(String productNumber) {
        this.productNumber = productNumber;
    }
}