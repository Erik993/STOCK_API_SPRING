package com.example.demoapi.repository;

import com.example.demoapi.model.Stock;
import com.example.demoapi.model.StockId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface StockRepository extends JpaRepository<Stock, StockId> {

    Optional<Stock> findBySalesLocationAndProductNumber(
            String salesLocation,
            String productNumber
    );
}


/*

------ BEFORE db IMPLEMENTATION-------------
@Repository
public class StockRepository {

    private final List<Stock> stocks = new ArrayList<>(List.of(
            new Stock("GB01", "10001", new BigDecimal("25")),
            new Stock("GB01", "10002", new BigDecimal("50")),
            new Stock("GB01", "12345", new BigDecimal("150")),
            new Stock("DE01", "10001", new BigDecimal("80")),
            new Stock("DE01", "12345", new BigDecimal("40"))
    ));

    public Stock findBySalesLocationAndProductNumber(String salesLocation, String productNumber) {
        for (Stock stock : stocks) {
            if (Objects.equals(stock.getSalesLocation(), salesLocation)
                    && Objects.equals(stock.getProductNumber(), productNumber)) {
                return stock;
            }
        }
        return null;
    }
}
*/