package org.example;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private String id_pedido;
    private List<Producto> canasta = new ArrayList<>();
    public Pedido() {
    }

    public Pedido(String id_pedido) {
        this.id_pedido = id_pedido;
    }

    public String getId_pedido() {
        return id_pedido;
    }

    public void setId_pedido(String id_pedido) {
        this.id_pedido = id_pedido;
    }

    public List<Producto> getCanasta() {
        return canasta;
    }

    public void setCanasta(List<Producto> canasta) {
        this.canasta = canasta;
    }

    public void agregar (Producto producto){
        this.canasta.add(producto);
    }
    public void mostrar_canasta(){
        for (Object a : canasta){
            System.out.println(a.toString());
        }
    }
    @Override
    public String toString() {
        return "Pedido{" +
                "canasta=" + canasta +
                ", id_pedido='" + id_pedido + '\'' +
                '}';
    }
}
