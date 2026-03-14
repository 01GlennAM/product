package com.example;

public class Product {

    private String id;
    private String name;
    private double price;
    private int stock;

    // Constructor vacío
    public Product() {
    }

    // Constructor con parámetros
    public Product(String id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    // Getters
    public String getIdAtributo() {
        return id;
    }

      public void setIdAtributo(String id) {
        this.id = id;
    }


    public String getNombreAtributo() {
        return name;
    }

     public void setNombreAtributo(String name) {
        this.name = name;
    }

    public double getPriceAtributo() {
        return price;
    }

    public void setPriceAtributo(double price) {
        if (price >= 0) {   
            this.price = price;
        }
    }


    public int getStockAtributo() {
        return stock;
    }

    public void setStockAtributo(int stock) {
        if (stock >= 0) {  
            this.stock = stock;
        }
    }

    // toString
    @Override
    public String toString() {
        return "Producto [ID: " + id + ", Nombre: " + name + 
               ", Precio: " + price + ", Stock: " + stock + "]";
    }
}
