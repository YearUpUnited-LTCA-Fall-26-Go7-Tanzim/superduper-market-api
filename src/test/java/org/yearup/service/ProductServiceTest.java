package org.yearup.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import org.yearup.models.Product;
import org.yearup.repository.ProductRepository;
import java.math.BigDecimal;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
@Sql(scripts = "classpath:test-insert-data.sql")
class ProductServiceTest
{
    @Autowired
    private ProductRepository productRepository;

    @Test
    public void search_withNoFilters_shouldReturn_everyProduct()
    {
        // arrange
        ProductService productService = new ProductService(productRepository);

        // act
        List<Product> actual = productService.search(null, null, null, null);

        // assert
        assertEquals(12, actual.size());
    }
    @Test
    public void update_shouldSave_theNewStock()
    {
        // arrange
        ProductService productService = new ProductService(productRepository);
        int productId = productRepository.findAll().get(0).getProductId();
        Product changes = new Product(productId, "Smartphone", new BigDecimal("499.99"), 1, "A smartphone", "Black", 75, false, "smartphone.jpg");

        // act
        Product actual = productService.update(productId, changes);

        // assert
        assertEquals(75, actual.getStock());
    }

}