package modelo;

import java.io.Serializable;

public class EquipoMedico extends Producto implements Serializable {

    // Atributos específicos
    private String tipoTratamiento;
    private String fechaCaducidad;
    private String contraindicaciones;

    // Constructor vacío
    public EquipoMedico() {}

    // Constructor con parámetros (incluye los de la superclase)
    public EquipoMedico(int id, String nombre, String tipo, int cantidad, String estado, String fechaIngreso,
                        Proveedor proveedor, Mision mision, Astronauta astronauta, Inventario inventario,
                        String tipoTratamiento, String fechaCaducidad, String contraindicaciones) {

        super(id, nombre, tipo, cantidad, estado, fechaIngreso, proveedor, mision, astronauta, inventario);
        this.tipoTratamiento = tipoTratamiento;
        this.fechaCaducidad = fechaCaducidad;
        this.contraindicaciones = contraindicaciones;
    }

    // Métodos get y set
    public String getTipoTratamiento() {
        return tipoTratamiento;
    }

    public void setTipoTratamiento(String tipoTratamiento) {
        this.tipoTratamiento = tipoTratamiento;
    }

    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(String fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    public String getContraindicaciones() {
        return contraindicaciones;
    }

    public void setContraindicaciones(String contraindicaciones) {
        this.contraindicaciones = contraindicaciones;
    }

    // Método propio
    public boolean requiereCondiciones() {
        // Ejemplo simbólico: si tiene contraindicaciones, requiere condiciones especiales
        return contraindicaciones != null && !contraindicaciones.isEmpty();
    }
}
