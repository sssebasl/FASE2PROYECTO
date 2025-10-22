package modelo;

import java.io.Serializable;

public class Proveedor implements Serializable {

    // Atributos
    private int id;
    private String nombre;
    private String contacto;
    private String paisOrigen;

    // Constructor vacío
    public Proveedor() {}

    // Constructor con parámetros
    public Proveedor(int id, String nombre, String contacto, String paisOrigen) {
        this.id = id;
        this.nombre = nombre;
        this.contacto = contacto;
        this.paisOrigen = paisOrigen;
    }

    // Métodos get y set
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public String getPaisOrigen() {
        return paisOrigen;
    }

    public void setPaisOrigen(String paisOrigen) {
        this.paisOrigen = paisOrigen;
    }
}
