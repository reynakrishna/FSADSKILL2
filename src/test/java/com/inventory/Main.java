package com.inventory;

public class Main {

    public static void main(String[] args) {

        Product p1 = new Product("Laptop","Gaming",80000,5);

        ProductDAO.insert(p1);

        ProductDAO.get(1);

        ProductDAO.update(1,75000,3);

        ProductDAO.delete(1);
    }
}
