package com.example.SampleAppDev;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;

@Component
public class ProductRepository
{
    private ArrayList<Product> products;

    public ProductRepository()
    {
        products = new ArrayList<>(
                Arrays.asList(
                        new Product(101,"sample"),
                        new Product(102,"sample2")
                )
        );
    }

    public ArrayList<Product> getProducts()
    {
        return products;
    }

    public Product getProductById(int id)
    {
        Product product = products.stream()
                .filter(prod -> prod.getId() == id)
                .findFirst()
                .get();
        return product;
    }

    public String addProduct(Product product)
    {
        products.add(product);

        return "product added...";
    }

    public Product updateProduct(int id, String name)
    {
        Product product = getProductById(id);
        product.setName(name);

        return product;
    }

    public String deleteProduct(int id)
    {
        Product product = getProductById(id);
        products.remove(product);

        return "product is deleted...";
    }
}
