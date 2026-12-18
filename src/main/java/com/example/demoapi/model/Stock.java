/*
<StockRetrieveResponse>
    <SalesLocation>GB01</SalesLocation>
    <CustomerNumber>10000001</CustomerNumber>
    <Product>
        <ProductNumber>10001</ProductNumber>
        <AvailableQuantity>25</AvailableQuantity>
    </Product>
    <Product>
        <ProductNumber>10002</ProductNumber>
        <AvailableQuantity>50</AvailableQuantity>
    </Product>
</StockRetrieveResponse>
*/ 


package com.example.demoapi.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "stock")
@IdClass(StockId.class)
public class Stock{

    @Id
    @Column(name = "sales_location")
    private String salesLocation;

    @Id
    @Column(name = "product_number")
    private String productNumber;

    @Column(name = "available_quantity")
    private BigDecimal availableQuantity;
    
    
    public Stock() {
    }

    public Stock(String salesLocation, String productNumber, BigDecimal availableQuantity){
        this.salesLocation = salesLocation;
        this.productNumber = productNumber;
        this.availableQuantity = availableQuantity;
    }

    public String getSalesLocation(){
        return salesLocation;
    }

    public void setSalesLocation(String salesLocation){
        this.salesLocation = salesLocation;
    }

    public String getProductNumber(){
        return productNumber;
    }

    public void setProductNumber(String productNumber){
        this.productNumber = productNumber;
    }

    public BigDecimal getAvailableQuantity(){
        return availableQuantity;
    }

    public void setAvailableQuantity(BigDecimal availableQuantity){
        this.availableQuantity = availableQuantity;
    }
}