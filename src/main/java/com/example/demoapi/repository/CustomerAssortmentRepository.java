package com.example.demoapi.repository;

import com.example.demoapi.model.CustomerAssortment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerAssortmentRepository
        extends JpaRepository<CustomerAssortment, Long> {

    List<CustomerAssortment> findByCustomerNumber(String customerNumber);
}

/*
---------BEFORE DB IMPLEMENTATION-----------
@Repository
public class CustomerAssortmentRepository {

    private final List<CustomerAssortment> assortments = List.of(
            new CustomerAssortment("10000001", "10001"),
            new CustomerAssortment("10000001", "10002"),
            new CustomerAssortment("10000001", "12345"),
            new CustomerAssortment("10000001", "20000"),
            new CustomerAssortment("10000002", "10001"),
            new CustomerAssortment("10000002", "12345")
    );

    public List<String> findProductNumbersByCustomerNumber(String customerNumber) {

        List<String> productNumbers = new ArrayList<>();

        for (CustomerAssortment assortment : assortments) {

            if (Objects.equals(assortment.getCustomerNumber(), customerNumber)) {
                productNumbers.add(assortment.getProductNumber());
            }
        }

        return productNumbers;
    }
}
*/
