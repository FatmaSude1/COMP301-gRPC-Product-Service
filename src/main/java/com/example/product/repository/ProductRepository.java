package com.example.product.repository;

import com.example.product.Product;

import java.util.List;
import java.util.Optional;

/**
 * TODO: Implement an in-memory repository containing at least seven products.
 * Include several categories and both available and unavailable products.
 *
 * After completing product.proto, import the generated Product message and
 * implement the methods below.
 */
public class ProductRepository {

    // TODO: Store products in an appropriate collection.
    private final List<Product> products = List.of(


            Product.newBuilder()
                    .setProductId(101)
                    .setName("Laptop")
                    .setDescription("Portable computer")
                    .setPrice(25000)
                    .setAvailable(true)
                    .setCategory("Electronics")
                    .setRating(4.8f)
                    .build(),

            Product.newBuilder()
                    .setProductId(102)
                    .setName("Headphones")
                    .setDescription("Wireless headphones")
                    .setPrice(1500)
                    .setAvailable(true)
                    .setCategory("Electronics")
                    .setRating(4.5f)
                    .build(),

            Product.newBuilder()
                    .setProductId(103)
                    .setName("Java Programming")
                    .setDescription("Java programming book")
                    .setPrice(450)
                    .setAvailable(true)
                    .setCategory("Books")
                    .setRating(4.7f)
                    .build(),

            Product.newBuilder()
                    .setProductId(104)
                    .setName("Python Programming")
                    .setDescription("Python programming book")
                    .setPrice(500)
                    .setAvailable(false)
                    .setCategory("Books")
                    .setRating(4.6f)
                    .build(),

            Product.newBuilder()
                    .setProductId(105)
                    .setName("Desk Lamp")
                    .setDescription("LED desk lamp")
                    .setPrice(750)
                    .setAvailable(true)
                    .setCategory("Home")
                    .setRating(4.2f)
                    .build(),

            Product.newBuilder()
                    .setProductId(106)
                    .setName("Coffee Machine")
                    .setDescription("Automatic coffee machine")
                    .setPrice(4500)
                    .setAvailable(false)
                    .setCategory("Home")
                    .setRating(4.4f)
                    .build(),

            Product.newBuilder()
                    .setProductId(107)
                    .setName("Backpack")
                    .setDescription("Laptop backpack")
                    .setPrice(900)
                    .setAvailable(true)
                    .setCategory("Accessories")
                    .setRating(4.3f)
                    .build()
    );

    public Optional<com.example.product.Product> findById(int productId) {
        // TODO: Find and return a product by its ID.
        return products.stream()
                .filter(product -> product.getProductId() == productId)
                .findFirst();
    }

    public List<com.example.product.Product> findAll() {
        // TODO: Return all products.
        return products;
    }


        // TODO: Return only products whose available field is true.
        public List<com.example.product.Product> findAvailable() {
            // TODO: Return only products whose available field is true.
            return products.stream()
                    .filter(product -> product.getAvailable())
                    .toList();
        }
    }

