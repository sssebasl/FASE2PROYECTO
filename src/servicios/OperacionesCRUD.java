package servicios;

import modelo.Producto;

public interface OperacionesCRUD {

    /**
     * Crea un nuevo producto (el tipo específico —Alimento, Herramienta o EquipoMedico—
     * será determinado desde la clase Cliente antes de llamar a este método).
     */
    void crear(Producto producto);

    /**
     * Muestra todos los productos almacenados.
     */
    void leer();

    /**
     * Actualiza los datos de un producto existente.
     * @param id Identificador del producto a actualizar.
     * @param productoActualizado Objeto con los nuevos datos.
     */
    void actualizar(int id, Producto productoActualizado);

    /**
     * Elimina un producto según su ID.
     * @param id Identificador del producto a eliminar.
     */
    void eliminar(int id);

    /**
     * Busca y devuelve un producto por su ID.
     * @param id Identificador del producto.
     * @return El producto encontrado o null si no existe.
     */
    Producto buscarPorId(int id);
}
