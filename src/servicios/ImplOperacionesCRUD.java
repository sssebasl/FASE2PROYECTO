package servicios;

import modelo.*;
import java.io.*;

public class ImplOperacionesCRUD implements OperacionesCRUD, Serializable {

    private Producto[] productos;
    private int contador;
    private static final String ARCHIVO = "productos.dat";

    // Constructor: carga productos si existen
    public ImplOperacionesCRUD() {
        productos = new Producto[100];
        contador = 0;
        deserializar(); // intenta cargar al crear
    }

    // -------------------- CREAR --------------------
    @Override
    public void crear(Producto producto) {
        if (contador < productos.length) {
            productos[contador] = producto;
            contador++;
            serializar(); // auto-guardar
            System.out.println("✅ Producto creado exitosamente.");
        } else {
            System.out.println("❌ No hay espacio disponible en el inventario.");
        }
    }

    // -------------------- READ BY ID --------------------
    @Override
    public Producto buscarPorId(int id) {
        for (int i = 0; i < contador; i++) {
            if (productos[i] != null && productos[i].getId() == id) {
                return productos[i];
            }
        }
        return null;
    }

    // -------------------- READ ALL --------------------
    @Override
    public void leer() {
        if (contador == 0) {
            System.out.println("⚠️ No hay productos registrados.");
            return;
        }
        System.out.println("📦 LISTA DE PRODUCTOS REGISTRADOS:");
        for (int i = 0; i < contador; i++) {
            Producto p = productos[i];
            if (p != null) {
                System.out.println("--------------------------------------");
                System.out.println("Tipo: " + p.getClass().getSimpleName());
                System.out.println("ID: " + p.getId());
                System.out.println("Nombre: " + p.getNombre());
                System.out.println("Tipo de producto: " + p.getTipo());
                System.out.println("Cantidad: " + p.getCantidad());
                System.out.println("Estado: " + p.getEstado());
                System.out.println("Fecha ingreso: " + p.getFechaIngreso());
            }
        }
    }

    // -------------------- UPDATE --------------------
    @Override
    public void actualizar(int id, Producto productoActualizado) {
        for (int i = 0; i < contador; i++) {
            if (productos[i] != null && productos[i].getId() == id) {
                productos[i] = productoActualizado;
                serializar();
                System.out.println("✅ Producto actualizado correctamente.");
                return;
            }
        }
        System.out.println("❌ No se encontró un producto con el ID " + id);
    }

    // -------------------- DELETE --------------------
    @Override
    public void eliminar(int id) {
        for (int i = 0; i < contador; i++) {
            if (productos[i] != null && productos[i].getId() == id) {
                for (int j = i; j < contador - 1; j++) {
                    productos[j] = productos[j + 1];
                }
                productos[contador - 1] = null;
                contador--;
                serializar();
                System.out.println("🗑️ Producto eliminado correctamente.");
                return;
            }
        }
        System.out.println("❌ No se encontró un producto con el ID " + id);
    }

    // -------------------- SERIALIZACIÓN (privadas) --------------------
    private void serializar() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO))) {
            oos.writeObject(productos);
            oos.writeInt(contador);
        } catch (IOException e) {
            System.out.println("⚠️ Error al guardar los datos: " + e.getMessage());
        }
    }

    private void deserializar() {
        File file = new File(ARCHIVO);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                Object obj = ois.readObject();
                if (obj instanceof Producto[]) {
                    productos = (Producto[]) obj;
                } else {
                    // si no coincide, reiniciar arreglo
                    productos = new Producto[100];
                    contador = 0;
                }
                contador = ois.readInt();
                // sanity check: si contador fuera inválido, corregir
                if (contador < 0 || contador > productos.length) {
                    contador = 0;
                }
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("⚠️ Error al cargar los datos: " + e.getMessage());
                // en caso de error, aseguramos estado consistente
                productos = new Producto[100];
                contador = 0;
            }
        } else {
            // archivo no existe -> estado por defecto
            productos = new Producto[100];
            contador = 0;
        }
    }

    // -------------------- MÉTODOS PÚBLICOS PARA LA VISTA --------------------
    /**
     * Guarda (serializa) los productos en disco.
     */
    public void guardar() {
        serializar();
        System.out.println("💾 Datos guardados en: " + ARCHIVO);
    }

    /**
     * Carga (deserializa) los productos desde disco y reemplaza el arreglo actual.
     */
    public void cargar() {
        deserializar();
        System.out.println("📂 Datos cargados desde: " + ARCHIVO);
    }
}
