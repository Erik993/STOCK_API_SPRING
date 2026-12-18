
package com.example.demoapi.model;

import java.io.Serializable;
import java.util.Objects;

public class StockId implements Serializable {

    private String salesLocation;
    private String productNumber;

    public StockId() {
    }

    public StockId(String salesLocation, String productNumber) {
        this.salesLocation = salesLocation;
        this.productNumber = productNumber;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof StockId stockId)) return false;

        return Objects.equals(salesLocation, stockId.salesLocation)
                && Objects.equals(productNumber, stockId.productNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(salesLocation, productNumber);
    }
}
