package view;

import controller.InventarioController;
import java.util.Scanner;

/**
 * Vista principal del sistema de inventario de Electronic SA.
 * Maneja la interacción con el usuario a través de la consola
 * y coordina con el controlador para ejecutar las operaciones.
 *
 * @author Electronic SA Development Team
 * @version 1.0
 */
public class InventarioView {

    private InventarioController controller;
    private Scanner scanner;

    /**
     * Constructor que inicializa la vista con su controlador
     */
    public InventarioView() {
        this.controller = new InventarioController();
        this.scanner = new Scanner(System.in);
    }

    /**
     * Método público para iniciar la aplicación
     * Llamado desde la clase Main
     */
    public void iniciarAplicacion() {
        System.out.println("===== SISTEMA DE INVENTARIO ELECTRONIC SA =====");
        System.out.println("Gestión de Productos Electrónicos");
        System.out.println("==================================================\n");

        ejecutarDemostracion();
        mostrarMenuInteractivo();
    }

    /**
     * Ejecuta una demostración automática de todas las funcionalidades
     */
    private void ejecutarDemostracion() {
        System.out.println("DEMOSTRACIÓN AUTOMÁTICA DEL SISTEMA");
        System.out.println("=====================================\n");

        // 1. Mostrar inventario inicial (con datos de prueba)
        mostrarSeccion("1. INVENTARIO INICIAL");
        System.out.println(controller.obtenerResumenInventario());

        // 2. Demostrar búsqueda de productos
        mostrarSeccion("2. BÚSQUEDA DE PRODUCTOS");
        System.out.println("Buscando 'laptop':");
        System.out.println(controller.buscarProducto("laptop"));
        System.out.println("\nBuscando 'auriculares' (producto agotado):");
        System.out.println(controller.buscarProducto("auriculares"));
        System.out.println("\nBuscando 'tablet' (stock bajo):");
        System.out.println(controller.buscarProducto("tablet"));

        // 3. Demostrar cálculo de descuentos (switch-case)
        mostrarSeccion("3. CÁLCULO DE DESCUENTOS (Switch-Case)");
        System.out.println("Descuento para laptop:");
        System.out.println(controller.calcularPrecioConDescuento("laptop"));
        System.out.println("\nDescuento para smartphone:");
        System.out.println(controller.calcularPrecioConDescuento("smartphone"));
        System.out.println("\nDescuento para cámara:");
        System.out.println(controller.calcularPrecioConDescuento("camara"));
        System.out.println("\nDescuento para televisor:");
        System.out.println(controller.calcularPrecioConDescuento("televisor"));

        // 4. Demostrar productos destacados (selección simple if)
        mostrarSeccion("4. PRODUCTOS DESTACADOS (Selección Simple IF)");
        System.out.println(controller.obtenerProductosDestacados());

        // 5. Demostrar reporte de stock bajo (selección doble if-else)
        mostrarSeccion("5. REPORTE DE STOCK BAJO (Selección Doble IF-ELSE)");
        System.out.println(controller.obtenerReporteStockBajo());

        // 6. Demostrar agregar producto
        mostrarSeccion("6. AGREGAR NUEVO PRODUCTO");
        System.out.println("Agregando 'monitor' al inventario:");
        System.out.println(controller.agregarProducto("monitor", 20, 350.00));

        // 7. Demostrar validaciones de error
        mostrarSeccion("7. VALIDACIONES DE ERROR");
        System.out.println("Intentando agregar producto con datos inválidos:");
        System.out.println(controller.agregarProducto("", -5, 0));
        System.out.println("\nIntentando buscar producto vacío:");
        System.out.println(controller.buscarProducto(""));
        System.out.println("\nIntentando buscar producto inexistente:");
        System.out.println(controller.buscarProducto("producto_inexistente"));

        System.out.println("\n¡Demostración completada exitosamente!");
        System.out.println("==================================================\n");
    }

    /**
     * Muestra el menú interactivo para que el usuario pruebe el sistema
     */
    private void mostrarMenuInteractivo() {
        System.out.println("MODO INTERACTIVO - Prueba el sistema tú mismo");
        System.out.println("===============================================\n");

        boolean continuar = true;

        while (continuar) {
            mostrarMenu();
            int opcion = leerOpcion();

            switch (opcion) {
                case 1:
                    buscarProductoInteractivo();
                    break;
                case 2:
                    agregarProductoInteractivo();
                    break;
                case 3:
                    calcularDescuentoInteractivo();
                    break;
                case 4:
                    System.out.println(controller.obtenerProductosDestacados());
                    break;
                case 5:
                    System.out.println(controller.obtenerReporteStockBajo());
                    break;
                case 6:
                    System.out.println(controller.obtenerResumenInventario());
                    break;
                case 7:
                    eliminarProductoInteractivo();
                    break;
                case 0:
                    continuar = false;
                    System.out.println("¡Gracias por usar el Sistema de Inventario Electronic SA!");
                    break;
                default:
                    System.out.println("Opción inválida. Por favor, seleccione una opción del 0 al 7.");
            }

            if (continuar) {
                System.out.println("\nPresione Enter para continuar...");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    /**
     * Muestra el menú de opciones
     */
    private void mostrarMenu() {
        System.out.println("\nMENÚ PRINCIPAL");
        System.out.println("=================");
        System.out.println("1. Buscar producto");
        System.out.println("2. Agregar producto");
        System.out.println("3. Calcular descuento");
        System.out.println("4. Ver productos destacados");
        System.out.println("5. Reporte de stock bajo");
        System.out.println("6. Resumen del inventario");
        System.out.println("7. Eliminar producto");
        System.out.println("0. Salir");
        System.out.print("\nSeleccione una opción: ");
    }

    /**
     * Lee una opción del menú con validación
     * @return Opción seleccionada
     */
    private int leerOpcion() {
        try {
            int opcion = Integer.parseInt(scanner.nextLine());
            return opcion;
        } catch (NumberFormatException e) {
            return -1; // Opción inválida
        }
    }

    /**
     * Maneja la búsqueda interactiva de productos
     */
    private void buscarProductoInteractivo() {
        System.out.print("Ingrese el tipo de producto a buscar: ");
        String tipo = scanner.nextLine();
        System.out.println("\n" + controller.buscarProducto(tipo));
    }

    /**
     * Maneja la adición interactiva de productos
     */
    private void agregarProductoInteractivo() {
        System.out.print("Ingrese el tipo de producto: ");
        String tipo = scanner.nextLine();

        System.out.print("Ingrese la cantidad: ");
        int cantidad;
        try {
            cantidad = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Cantidad inválida. Debe ser un número entero.");
            return;
        }

        System.out.print("Ingrese el precio: ");
        double precio;
        try {
            precio = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Precio inválido. Debe ser un número decimal.");
            return;
        }

        System.out.println("\n" + controller.agregarProducto(tipo, cantidad, precio));
    }

    /**
     * Maneja el cálculo interactivo de descuentos
     */
    private void calcularDescuentoInteractivo() {
        System.out.print("Ingrese el tipo de producto para calcular descuento: ");
        String tipo = scanner.nextLine();
        System.out.println("\n" + controller.calcularPrecioConDescuento(tipo));
    }

    /**
     * Maneja la eliminación interactiva de productos
     */
    private void eliminarProductoInteractivo() {
        System.out.print("Ingrese el tipo de producto a eliminar: ");
        String tipo = scanner.nextLine();
        System.out.println("\n" + controller.eliminarProducto(tipo));
    }

    /**
     * Muestra una sección con formato
     * @param titulo Título de la sección
     */
    private void mostrarSeccion(String titulo) {
        System.out.println("\n" + titulo);
        System.out.println("-".repeat(titulo.length()));
    }
}
