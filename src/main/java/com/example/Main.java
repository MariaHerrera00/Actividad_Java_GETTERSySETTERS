package com.example;

public class Main {

    public static void main(String[] args) {

        // Crear dos objetos
        Product product1 = new Product();
        Product product2 = new Product();

        // Usar setters
        product1.setId("P001");
        product1.setName("Laptop");
        product1.setPrice(2500000);
        product1.setStock(10);

        product2.setId("P002");
        product2.setName("Mouse");
        product2.setPrice(50000);
        product2.setStock(50);

        // Usar getters para imprimir al menos dos atributos
        System.out.println("Product 1 Name: " + product1.getName());
        System.out.println("Product 1 Price: " + product1.getPrice());

        System.out.println("Product 2 Name: " + product2.getName());
        System.out.println("Product 2 Stock: " + product2.getStock());

        // Usar toString()
        System.out.println("\nFull Product Info:");
        System.out.println(product1.toString());
        System.out.println(product2.toString());
    }
}