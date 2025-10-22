package modelo;

import java.io.Serializable;

public abstract class Producto implements Serializable {

    // Atributos
    private int id;
    private String nombre;
    private String tipo;
    private int cantidad;
    private String estado;
    private String fechaIngreso;

    // Relaciones con otras clases
    private Proveedor proveedor;
    private Mision mision;
    private Astronauta astronauta;
    private Inventario inventario;

    // Constructor vacío
    public Producto() {}

    // Constructor con parámetros
    public Producto(int id, String nombre, String tipo, int cantidad, String estado, String fechaIngreso,
                    Proveedor proveedor, Mision mision, Astronauta astronauta, Inventario inventario) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.estado = estado;
        this.fechaIngreso = fechaIngreso;
        this.proveedor = proveedor;
        this.mision = mision;
        this.astronauta = astronauta;
        this.inventario = inventario;
    }

    // Métodos get
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public String getEstado() {
        return estado;
    }

    public String getFechaIngreso() {
        return fechaIngreso;
    }

    // Getters para las relaciones
    public Proveedor getProveedor() {
        return proveedor;
    }

    public Mision getMision() {
        return mision;
    }

    public Astronauta getAstronauta() {
        return astronauta;
    }

    public Inventario getInventario() {
        return inventario;
    }

    // ----------------- Setters (necesarios para actualizar) -----------------
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setFechaIngreso(String fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public void setMision(Mision mision) {
        this.mision = mision;
    }

    public void setAstronauta(Astronauta astronauta) {
        this.astronauta = astronauta;
    }

    public void setInventario(Inventario inventario) {
        this.inventario = inventario;
    }
}
