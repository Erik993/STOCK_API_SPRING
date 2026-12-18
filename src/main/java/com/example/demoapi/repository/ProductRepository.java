
package com.example.demoapi.repository;

import com.example.demoapi.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, String> {

        //Product findByProductNumber(String productNumber);

}




/*

-----------BEFORE DB IMPLEMENTATION--------------


package com.example.demoapi.repository;

import com.example.demoapi.model.Product;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

@Repository
public class ProductRepository {

    private final List<Product> products = List.of(
            new Product(
                    "10001",
                    "Wireless Mouse",
                    "Wireless optical mouse",
                    "Electronics",
                    "EA",
                    new BigDecimal("0.15"),
                    "KG"
            ),
            new Product(
                    "10002",
                    "USB Keyboard",
                    "Wireless USB keyboard",
                    "Electronics",
                    "EA",
                    new BigDecimal("0.75"),
                    "KG"
            ),
            new Product(
                    "12345",
                    "Laptop",
                    "Business laptop 15 inch",
                    "Computers",
                    "EA",
                    new BigDecimal("1.80"),
                    "KG"
            ),
            new Product(
                    "20000",
                    "Office Chair",
                    "Ergonomic office chair",
                    "Furniture",
                    "EA",
                    new BigDecimal("12.50"),
                    "KG"
            )
    );

    public Product findByProductNumber(String productNumber) {
        for (Product product : products) {
            if (Objects.equals(product.getProductNumber(), productNumber)) {
                return product;
            }
        }

        return null;
    }
}
*/

