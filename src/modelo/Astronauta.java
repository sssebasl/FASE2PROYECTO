package modelo;

import java.io.Serializable;

public class Astronauta implements Serializable {

    // Atributos
    private int id;
    private String nombre;
    private String rango;
    private int edad;
    private String especialidad;
    private int cantidadAsignados;

    // Constructor vacío
    public Astronauta() {}

    // Constructor con parámetros
    public Astronauta(int id, String nombre, String rango, int edad, String especialidad, int cantidadAsignados) {
        this.id = id;
        this.nombre = nombre;
        this.rango = rango;
        this.edad = edad;
        this.especialidad = especialidad;
        this.cantidadAsignados = cantidadAsignados;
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

    public String getRango() {
        return rango;
    }

    public void setRango(String rango) {
        this.rango = rango;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public int getCantidadAsignados() {
        return cantidadAsignados;
    }

    public void setCantidadAsignados(int cantidadAsignados) {
        this.cantidadAsignados = cantidadAsignados;
    }
}
