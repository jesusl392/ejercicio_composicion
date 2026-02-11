package org.example;

public class Main {
    public static void main(String[] args) {
        Producto c1 = new Producto("45","arveja",3000);
        Producto c2 = new Producto("34","papa",4000);
        Pedido p1 = new Pedido("345");
        p1.agregar(c2);

    }
}