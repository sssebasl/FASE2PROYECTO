package vista;

import modelo.*;
import servicios.*;
import java.util.Scanner;

public class Cliente {

    private static ImplOperacionesCRUD crud = new ImplOperacionesCRUD();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("\n===== SISTEMA DE GESTIÓN DE INSUMOS ESPACIALES =====");
            System.out.println("1. Crear producto");
            System.out.println("2. Buscar producto por ID");
            System.out.println("3. Mostrar todos los productos");
            System.out.println("4. Actualizar producto");
            System.out.println("5. Eliminar producto");
            System.out.println("6. Guardar datos (serializar)");
            System.out.println("7. Cargar datos (deserializar)");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1 -> crearProducto();
                case 2 -> buscarProductoPorId();
                case 3 -> crud.leer();
                case 4 -> actualizarProducto();
                case 5 -> eliminarProducto();
                case 6 -> crud.guardar();
                case 7 -> crud.cargar();
                case 0 -> System.out.println("👋 Saliendo del sistema...");
                default -> System.out.println("⚠️ Opción no válida.");
            }
        } while (opcion != 0);
    }

    // ------------------- CREAR -------------------
    private static void crearProducto() {
        System.out.println("\nSeleccione el tipo de producto:");
        System.out.println("1. Alimento");
        System.out.println("2. Herramienta");
        System.out.println("3. Equipo Médico");
        System.out.print("Opción: ");
        int tipoOpcion = sc.nextInt();
        sc.nextLine();

        System.out.print("ID: ");
        int id = sc.nextInt(); sc.nextLine();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Tipo: ");
        String tipo = sc.nextLine();
        System.out.print("Cantidad: ");
        int cantidad = sc.nextInt(); sc.nextLine();
        System.out.print("Estado: ");
        String estado = sc.nextLine();
        System.out.print("Fecha de ingreso: ");
        String fechaIngreso = sc.nextLine();

        // Por simplicidad, se crean con valores básicos
        Proveedor proveedor = new Proveedor(1, "ProveedorX", "contacto@espacio.com", "EEUU");
        Mision mision = new Mision(1, "Misión Alpha", "2025-01-01", "2025-06-01", "Exploración lunar");
        Astronauta astronauta = new Astronauta(1, "Neil Armstrong", "Comandante", 40, "Piloto", 1);
        Inventario inventario = new Inventario(1, 100, 1000);

        Producto producto = null;

        switch (tipoOpcion) {
            case 1 -> {
                System.out.print("Fecha de caducidad: ");
                String fechaCad = sc.nextLine();
                System.out.print("Calorías: ");
                int calorias = sc.nextInt(); sc.nextLine();
                System.out.print("¿Es bebida? (true/false): ");
                boolean bebida = sc.nextBoolean(); sc.nextLine();
                producto = new Alimento(id, nombre, tipo, cantidad, estado, fechaIngreso, proveedor, mision, astronauta, inventario, fechaCad, calorias, bebida);
            }
            case 2 -> {
                System.out.print("Uso: ");
                String uso = sc.nextLine();
                System.out.print("Tamaño: ");
                String tamano = sc.nextLine();
                System.out.print("Material: ");
                String material = sc.nextLine();
                producto = new Herramienta(id, nombre, tipo, cantidad, estado, fechaIngreso, proveedor, mision, astronauta, inventario, uso, tamano, material);
            }
            case 3 -> {
                System.out.print("Tipo de tratamiento: ");
                String tipoTratamiento = sc.nextLine();
                System.out.print("Fecha de caducidad: ");
                String fechaCad = sc.nextLine();
                System.out.print("Contraindicaciones: ");
                String contra = sc.nextLine();
                producto = new EquipoMedico(id, nombre, tipo, cantidad, estado, fechaIngreso, proveedor, mision, astronauta, inventario, tipoTratamiento, fechaCad, contra);
            }
            default -> System.out.println("⚠️ Tipo no válido.");
        }

        if (producto != null) {
            crud.crear(producto);
        }
    }

    // ------------------- BUSCAR POR ID -------------------
    private static void buscarProductoPorId() {
        System.out.print("\nIngrese el ID del producto: ");
        int id = sc.nextInt();
        sc.nextLine();

        Producto p = crud.buscarPorId(id);
        if (p != null) {
            System.out.println("✅ Producto encontrado:");
            System.out.println("Tipo: " + p.getClass().getSimpleName());
            System.out.println("ID: " + p.getId());
            System.out.println("Nombre: " + p.getNombre());
            System.out.println("Cantidad: " + p.getCantidad());
            System.out.println("Estado: " + p.getEstado());
        } else {
            System.out.println("❌ No se encontró un producto con ese ID.");
        }
    }

    // ------------------- ACTUALIZAR -------------------
    private static void actualizarProducto() {
        System.out.print("\nIngrese el ID del producto a actualizar: ");
        int id = sc.nextInt(); sc.nextLine();
        Producto existente = crud.buscarPorId(id);

        if (existente == null) {
            System.out.println("❌ Producto no encontrado.");
            return;
        }

        System.out.print("Nuevo nombre (" + existente.getNombre() + "): ");
        String nuevoNombre = sc.nextLine();
        System.out.print("Nueva cantidad (" + existente.getCantidad() + "): ");
        int nuevaCantidad = sc.nextInt(); sc.nextLine();
        System.out.print("Nuevo estado (" + existente.getEstado() + "): ");
        String nuevoEstado = sc.nextLine();

        existente.setNombre(nuevoNombre);
        existente.setCantidad(nuevaCantidad);
        existente.setEstado(nuevoEstado);

        crud.actualizar(id, existente);
    }

    // ------------------- ELIMINAR -------------------
    private static void eliminarProducto() {
        System.out.print("\nIngrese el ID del producto a eliminar: ");
        int id = sc.nextInt();
        sc.nextLine();
        crud.eliminar(id);
    }
}
