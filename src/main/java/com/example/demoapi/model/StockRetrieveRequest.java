
package com.example.demoapi.model;

public class StockRetrieveRequest {

    private String salesLocation;
    private String customerNumber;

    public StockRetrieveRequest() {
    }

    public StockRetrieveRequest(String salesLocation, String customerNumber) {
        this.salesLocation = salesLocation;
        this.customerNumber = customerNumber;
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
}
