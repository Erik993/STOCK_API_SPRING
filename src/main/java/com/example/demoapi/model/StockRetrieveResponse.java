
package com.example.demoapi.model;

import java.util.List;

public class StockRetrieveResponse {

    private String salesLocation;
    private String customerNumber;
    private List<StockRetrieveItem> products;

    public StockRetrieveResponse() {
    }

    public StockRetrieveResponse(
            String salesLocation,
            String customerNumber,
            List<StockRetrieveItem> products) {

        this.salesLocation = salesLocation;
        this.customerNumber = customerNumber;
        this.products = products;
    }

    public String getSalesLocation() {
        return salesLocation;
    }

    public void setSalesLocation(String salesLocation) {
        this.salesLocation = salesLocation;
    }

    public String getCustomerNumber() {
        return customerNumber;
    }

    public void setCustomerNumber(String customerNumber) {
        this.customerNumber = customerNumber;
    }

    public List<StockRetrieveItem> getProducts() {
        return products;
    }

    public void setProducts(List<StockRetrieveItem> products) {
        this.products = products;
    }
}