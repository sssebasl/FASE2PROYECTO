package modelo;

import java.io.Serializable;

public class Inventario implements Serializable {

    // Atributos
    private int id;
    private int cantidadProductos;
    private int capacidadMaxima;

    // Constructor vacío
    public Inventario() {}

    // Constructor con parámetros
    public Inventario(int id, int cantidadProductos, int capacidadMaxima) {
        this.id = id;
        this.cantidadProductos = cantidadProductos;
        this.capacidadMaxima = capacidadMaxima;
    }

    // Métodos get y set
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCantidadProductos() {
        return cantidadProductos;
    }

    public void setCantidadProductos(int cantidadProductos) {
        this.cantidadProductos = cantidadProductos;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }
}
