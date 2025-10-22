package modelo;

import java.io.Serializable;

public class Alimento extends Producto implements Serializable {

    // Atributos específicos
    private String fechaCaducidad;
    private int calorias;
    private boolean bebida;

    // Constructor vacío
    public Alimento() {}

    // Constructor con parámetros (incluye los de la superclase)
    public Alimento(int id, String nombre, String tipo, int cantidad, String estado, String fechaIngreso,
                    Proveedor proveedor, Mision mision, Astronauta astronauta, Inventario inventario,
                    String fechaCaducidad, int calorias, boolean bebida) {

        super(id, nombre, tipo, cantidad, estado, fechaIngreso, proveedor, mision, astronauta, inventario);
        this.fechaCaducidad = fechaCaducidad;
        this.calorias = calorias;
        this.bebida = bebida;
    }

    // Métodos get y set
    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(String fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    public int getCalorias() {
        return calorias;
    }

    public void setCalorias(int calorias) {
        this.calorias = calorias;
    }

    public boolean isBebida() {
        return bebida;
    }

    public void setBebida(boolean bebida) {
        this.bebida = bebida;
    }

    // Método propio
    public boolean esVencido() {
        // Aquí podrías implementar la lógica real para verificar la fecha
        // Por ahora devolvemos un valor simbólico
        return false;
    }
}
