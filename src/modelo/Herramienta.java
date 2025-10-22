package modelo;

import java.io.Serializable;

public class Herramienta extends Producto implements Serializable {

    // Atributos específicos
    private String uso;
    private String tamaño;
    private String material;

    // Constructor vacío
    public Herramienta() {}

    // Constructor con parámetros (incluye los de la superclase)
    public Herramienta(int id, String nombre, String tipo, int cantidad, String estado, String fechaIngreso,
                       Proveedor proveedor, Mision mision, Astronauta astronauta, Inventario inventario,
                       String uso, String tamaño, String material) {

        super(id, nombre, tipo, cantidad, estado, fechaIngreso, proveedor, mision, astronauta, inventario);
        this.uso = uso;
        this.tamaño = tamaño;
        this.material = material;
    }

    // Métodos get y set
    public String getUso() {
        return uso;
    }

    public void setUso(String uso) {
        this.uso = uso;
    }

    public String getTamaño() {
        return tamaño;
    }

    public void setTamaño(String tamaño) {
        this.tamaño = tamaño;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    // Método propio
    public boolean esFragil() {
        // Lógica ficticia o simbólica por ahora
        return material != null && material.equalsIgnoreCase("vidrio");
    }
}
