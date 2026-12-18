
package com.example.demoapi.service;

import com.example.demoapi.model.Stock;
import com.example.demoapi.model.StockRetrieveRequest;
import com.example.demoapi.model.StockRetrieveResponse;
import com.example.demoapi.model.StockRetrieveItem;
import com.example.demoapi.model.CustomerAssortment;

import com.example.demoapi.repository.StockRepository;
import com.example.demoapi.repository.CustomerAssortmentRepository;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class StockService {

    private final StockRepository stockRepository;
    private final CustomerAssortmentRepository customerAssortmentRepository;


    public StockService(StockRepository stockRepository,CustomerAssortmentRepository customerAssortmentRepository) {
        this.stockRepository = stockRepository;
        this.customerAssortmentRepository = customerAssortmentRepository;
    }


    public Stock findBySalesLocationAndProductNumber(String salesLocation,String productNumber) {
        return stockRepository.findBySalesLocationAndProductNumber(salesLocation, productNumber).orElse(null);
    }


    public StockRetrieveResponse retrieveStock(StockRetrieveRequest request) {

        String salesLocation = request.getSalesLocation();
        String customerNumber = request.getCustomerNumber();

        List<String> productNumbers = customerAssortmentRepository
                .findByCustomerNumber(customerNumber)
                .stream()
                .map(CustomerAssortment::getProductNumber)
                .toList();

        List<StockRetrieveItem> responseProducts = new ArrayList<>();

        for (String productNumber : productNumbers) {

            Stock stock = stockRepository.findBySalesLocationAndProductNumber(salesLocation, productNumber)
                .orElse(null);

            BigDecimal availableQuantity;

            if (stock != null) {
                availableQuantity = stock.getAvailableQuantity();
            } else {
                availableQuantity = BigDecimal.ZERO;
            }

            responseProducts.add(new StockRetrieveItem(productNumber, availableQuantity));
        }

        return new StockRetrieveResponse(salesLocation, customerNumber,responseProducts);
    }
}


    /*
    public Stock findBySalesLocationAndProductNumber(String salesLocation, String productNumber) {

        return stockRepository.findBySalesLocationAndProductNumber(salesLocation,productNumber);
    }

    public StockRetrieveResponse retrieveStock(StockRetrieveRequest request) {

        String salesLocation = request.getSalesLocation();
        String customerNumber = request.getCustomerNumber();

        List<String> productNumbers = 
            customerAssortmentRepository.findProductNumbersByCustomerNumber(customerNumber);

        List<StockRetrieveItem> responseProducts = new ArrayList<>();

        for (String productNumber : productNumbers) {

            Stock stock = stockRepository.findBySalesLocationAndProductNumber(salesLocation,productNumber);

            BigDecimal availableQuantity;

            if (stock != null) {
                availableQuantity = stock.getAvailableQuantity();
            } else {
                availableQuantity = BigDecimal.ZERO;
            }

            responseProducts.add(new StockRetrieveItem(productNumber, availableQuantity));
        }

        return new StockRetrieveResponse(salesLocation, customerNumber,responseProducts);
    }
    */
