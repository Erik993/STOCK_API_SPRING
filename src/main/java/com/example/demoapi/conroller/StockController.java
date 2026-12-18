package com.example.demoapi.controller;

import com.example.demoapi.service.StockService;
import com.example.demoapi.model.Stock;
import com.example.demoapi.model.StockRetrieveRequest;
import com.example.demoapi.model.StockRetrieveResponse;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/v1/stock")
public class StockController {

    private final StockService stockService;

    public StockController(StockService stockService) {
        this.stockService = stockService;
    }

    //request sample: GET /api/v1/stock?salesLocation=GB01&productNumber=10001
    @GetMapping
    public ResponseEntity<Stock> getStock(@RequestParam String salesLocation, @RequestParam String productNumber) {

    Stock stock = stockService.findBySalesLocationAndProductNumber(salesLocation,productNumber);

    if (stock != null) {
        return ResponseEntity.ok(stock);
    } else {
        return ResponseEntity.notFound().build();
    }
}

/*

request body:
<StockRetrieveRequest>
    <SalesLocation>GB01</SalesLocation>
    <CustomerNumber>10000001</CustomerNumber>
</StockRetrieveRequest>

response body:
<StockRetrieveResponse>
    <SalesLocation>GB01</SalesLocation>
    <CustomerNumber>10000001</CustomerNumber>
    <Products>
        <Product>
            <ProductNumber>10001</ProductNumber>
            <AvailableQuantity>25</AvailableQuantity>
        </Product>
        <Product>
            <ProductNumber>10002</ProductNumber>
            <AvailableQuantity>50</AvailableQuantity>
        </Product>
    </Products>
</StockRetrieveResponse>

*/

    @PostMapping("/retrieve")
    public ResponseEntity<StockRetrieveResponse> retrieveStock(@RequestBody StockRetrieveRequest request) {
        StockRetrieveResponse response = stockService.retrieveStock(request);

        return ResponseEntity.ok(response);
    }

}
