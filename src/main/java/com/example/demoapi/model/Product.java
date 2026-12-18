/*
<ProductResponse>
    <ProductNumber>10001</ProductNumber>
    <ProductName>Wireless Mouse</ProductName>
    <Description>Wireless optical mouse</Description>
    <ProductCategory>Electronics</ProductCategory>
    <Unit>EA</Unit>
    <Weight>0.15</Weight>
    <WeightUnit>KG</WeightUnit>
</ProductResponse>
*/ 


package com.example.demoapi.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "products")
public class Product{

    @Id
    @Column(name = "product_number")
    private String productNumber;

    @Column(name = "product_name")
    private String productName;

    @Column(name = "description")
    private String description;

    @Column(name = "product_category")
    private String productCategory;

    @Column(name = "unit")
    private String unit;

    @Column(name = "weight")
    private BigDecimal weight;

    @Column(name = "weight_unit")
    private String weightUnit;

    public Product() {
    }

    public Product(String productNumber, String productName, String description, String productCategory, 
        String unit, BigDecimal weight, String weightUnit){
        this.productNumber = productNumber;
        this.productName = productName;
        this.description = description;
        this.productCategory = productCategory;
        this.unit = unit;
        this.weight = weight;
        this.weightUnit = weightUnit;
    }

    public String getProductNumber(){
        return productNumber;
    }

    public void setProductNumber(String productNumber) {
        this.productNumber = productNumber;
    }

    public String getProductName(){
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getDescription(){
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getProductCategory(){
        return productCategory;
    }

    public void setProductCategory(String productCategory) {
        this.productCategory = productCategory;
    }

    public String getUnit(){
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public BigDecimal getWeight(){
        return weight;
    }

    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }

    public String getWeightUnit(){
        return weightUnit;
    }

    public void setWeightUnit(String weightUnit) {
        this.weightUnit = weightUnit;
    }

}