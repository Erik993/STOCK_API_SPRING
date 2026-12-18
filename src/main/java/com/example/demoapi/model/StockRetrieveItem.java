
package com.example.demoapi.model;

import java.math.BigDecimal;

public class StockRetrieveItem {

    private String productNumber;
    private BigDecimal availableQuantity;

    public StockRetrieveItem() {
    }

    public StockRetrieveItem(String productNumber, BigDecimal availableQuantity) {
        this.productNumber = productNumber;
        this.availableQuantity = availableQuantity;
    }

    public String getProductNumber() {
        return productNumber;
    }

    public void setProductNumber(String productNumber) {
        this.productNumber = productNumber;
    }

    public BigDecimal getAvailableQuantity() {
        return availableQuantity;
    }

    public void setAvailableQuantity(BigDecimal availableQuantity) {
        this.availableQuantity = availableQuantity;
    }
}
