package com.example;

public class Main {
    public static void main(String[] args) {
        Product p1 = new Product("P123", "Laptop", 1200.0, 50);
        Product p2 = new Product("P000", "teclado", 38.0, 180);
        Product p3 = new Product("P020", "raton", 15.0, 90);
        
        //setters para trasformar

        p1.setPriceAtributo(1100.0);
        p2.setStockAtributo(80);
        p3.setStockAtributo(40);

        System.out.println("Nombre producto 1: " + p1.getNombreAtributo());
        System.out.println("Precio producto 1: " + p1.getPriceAtributo());

        System.out.println("Nombre producto 2: " + p2.getNombreAtributo());
        System.out.println("Precio producto 2: " + p2.getPriceAtributo());

        System.out.println("Nombre producto 3: " + p3.getNombreAtributo());
        System.out.println("Precio producto 3: " + p3.getPriceAtributo());

        
        // toString
        System.out.println(p1.toString());
        System.out.println(p2.toString());
        System.out.println(p3.toString());
    }
}
