package controller;

import model.Inventario;
import model.Producto;
import java.util.List;

/**
 * Controlador principal del sistema de inventario de Electronic SA.
 * Gestiona la lógica de negocio y coordina las operaciones entre
 * el modelo (Inventario/Producto) y la vista (InventarioView).
 *
 * @author Electronic SA Development Team
 * @version 1.0
 */
public class InventarioController {

    // Instancia del modelo de inventario
    private Inventario inventario;

    /**
     * Constructor que inicializa el controlador con un inventario vacío
     */
    public InventarioController() {
        this.inventario = new Inventario();
        inicializarInventarioConDatosPrueba();
    }

    /**
     * Constructor que permite inyectar un inventario específico
     * @param inventario Instancia de inventario a utilizar
     */
    public InventarioController(Inventario inventario) {
        this.inventario = inventario != null ? inventario : new Inventario();
    }

    /**
     * Agrega un nuevo producto al inventario con validaciones
     * @param tipo Tipo de producto
     * @param cantidad Cantidad inicial
     * @param precio Precio unitario
     * @return Mensaje de resultado de la operación
     */
    public String agregarProducto(String tipo, int cantidad, double precio) {
        // Validación de entrada usando if-else
        if (tipo == null || tipo.trim().isEmpty()) {
            return "Error: El tipo de producto no puede estar vacío.";
        } else if (cantidad < 0) {
            return "Error: La cantidad no puede ser negativa.";
        } else if (precio <= 0) {
            return "Error: El precio debe ser mayor a cero.";
        }

        // Verificar si el producto ya existe
        if (inventario.existeProducto(tipo)) {
            return "Error: Ya existe un producto de tipo '" + tipo + "' en el inventario.";
        }

        // Crear y agregar el producto
        Producto nuevoProducto = new Producto(tipo.trim(), cantidad, precio);
        boolean agregado = inventario.agregarProducto(nuevoProducto);

        if (agregado) {
            return "Producto '" + tipo + "' agregado exitosamente al inventario.";
        } else {
            return "Error: No se pudo agregar el producto al inventario.";
        }
    }

    /**
     * Busca un producto por tipo con validaciones
     * @param tipo Tipo de producto a buscar
     * @return Información del producto o mensaje de error
     */
    public String buscarProducto(String tipo) {
        // Validación de existencia usando if-else
        if (tipo == null || tipo.trim().isEmpty()) {
            return "Error: Debe especificar un tipo de producto para buscar.";
        }

        Producto producto = inventario.buscarProductoPorTipo(tipo);

        if (producto != null) {
            // Ejemplo de selección doble if-else para avisar de stock
            if (producto.estaAgotado()) {
                return "⚠️ PRODUCTO AGOTADO: " + producto.toString() +
                       " - Necesita reabastecimiento urgente.";
            } else if (producto.getCantidad() < 5) {
                return "⚠️ STOCK BAJO: " + producto.toString() +
                       " - Considere reabastecer pronto.";
            } else {
                return "✅ Producto encontrado: " + producto.toString();
            }
        } else {
            return "❌ Producto '" + tipo + "' no encontrado en el inventario.";
        }
    }

    /**
     * Calcula precio con descuento usando switch-case
     * @param tipo Tipo de producto
     * @return Información del precio con descuento aplicado
     */
    public String calcularPrecioConDescuento(String tipo) {
        // Guard clause - validación temprana
        if (tipo == null || tipo.trim().isEmpty()) {
            return "Error: Debe especificar un tipo de producto.";
        }

        Producto producto = inventario.buscarProductoPorTipo(tipo);
        if (producto == null) {
            return "Error: Producto '" + tipo + "' no encontrado.";
        }

        double precioOriginal = producto.getPrecio();
        double precioConDescuento = inventario.calcularPrecioConDescuento(producto);

        // Determinar el porcentaje de descuento aplicado usando switch-case
        String tipoDescuento = determinarTipoDescuento(producto.getTipo());

        if (precioConDescuento < precioOriginal) {
            double descuentoAplicado = ((precioOriginal - precioConDescuento) / precioOriginal) * 100;
            return String.format("💰 Descuento aplicado (%s): Precio original: $%.2f | " +
                               "Precio con descuento: $%.2f | Ahorro: %.1f%%",
                               tipoDescuento, precioOriginal, precioConDescuento, descuentoAplicado);
        } else {
            return String.format("ℹ️ Producto no elegible para descuento: %s - Precio: $%.2f",
                               producto.getTipo(), precioOriginal);
        }
    }

    /**
     * Determina el tipo de descuento usando switch-case
     * @param tipo Tipo de producto
     * @return Descripción del descuento
     */
    private String determinarTipoDescuento(String tipo) {
        // Ejemplo de selección múltiple switch-case para descuentos personalizados
        switch (tipo.toLowerCase()) {
            case "laptop":
                return "Descuento Premium Laptops 15%";
            case "smartphone":
                return "Descuento Móviles 10%";
            case "camara":
            case "camara digital":
                return "Descuento Fotografía 12%";
            case "televisor":
            case "tv":
                return "Descuento Entretenimiento 8%";
            default:
                return "Descuento General 5%";
        }
    }

    /**
     * Obtiene productos destacados (ejemplo de selección simple con if)
     * @return Lista formateada de productos destacados
     */
    public String obtenerProductosDestacados() {
        List<Producto> destacados = inventario.obtenerProductosDestacados();

        // Ejemplo de selección simple con if
        if (destacados.isEmpty()) {
            return "No hay productos destacados en el inventario actual.";
        }

        StringBuilder resultado = new StringBuilder("🌟 PRODUCTOS DESTACADOS (Precio > $1000):\n");
        for (Producto producto : destacados) {
            resultado.append("- ").append(producto.toString()).append("\n");
        }

        return resultado.toString();
    }

    /**
     * Obtiene reporte de stock bajo con validaciones
     * @return Reporte formateado de productos con stock bajo
     */
    public String obtenerReporteStockBajo() {
        List<Producto> stockBajo = inventario.obtenerProductosStockBajo();

        if (stockBajo.isEmpty()) {
            return "✅ Todos los productos tienen stock adecuado.";
        }

        StringBuilder reporte = new StringBuilder("📊 REPORTE DE STOCK BAJO:\n");

        for (Producto producto : stockBajo) {
            // Ejemplo de selección doble if-else para categorizar alertas
            if (producto.getCantidad() == 0) {
                reporte.append("🔴 AGOTADO: ").append(producto.toString()).append("\n");
            } else if (producto.getCantidad() < 3) {
                reporte.append("🟡 CRÍTICO: ").append(producto.toString()).append("\n");
            } else {
                reporte.append("🟠 BAJO: ").append(producto.toString()).append("\n");
            }
        }

        return reporte.toString();
    }

    /**
     * Elimina un producto del inventario con validaciones
     * @param tipo Tipo de producto a eliminar
     * @return Mensaje de resultado de la operación
     */
    public String eliminarProducto(String tipo) {
        // Validación de entrada
        if (tipo == null || tipo.trim().isEmpty()) {
            return "Error: Debe especificar un tipo de producto para eliminar.";
        }

        // Verificar existencia antes de eliminar
        if (!inventario.existeProducto(tipo)) {
            return "Error: Producto '" + tipo + "' no existe en el inventario.";
        }

        boolean eliminado = inventario.eliminarProducto(tipo);

        if (eliminado) {
            return "Producto '" + tipo + "' eliminado exitosamente del inventario.";
        } else {
            return "Error: No se pudo eliminar el producto '" + tipo + "'.";
        }
    }

    /**
     * Obtiene resumen completo del inventario
     * @return Resumen formateado del inventario
     */
    public String obtenerResumenInventario() {
        List<Producto> productos = inventario.obtenerTodosLosProductos();
        
        if (productos.isEmpty()) {
            return "El inventario está vacío.";
        }
        
        StringBuilder resumen = new StringBuilder();
        resumen.append("📋 RESUMEN DEL INVENTARIO\n");
        resumen.append("========================\n");
        resumen.append(String.format("Total de productos: %d\n", inventario.obtenerTotalProductos()));
        resumen.append(String.format("Valor total: $%.2f\n\n", inventario.calcularValorTotalInventario()));
        
        resumen.append("PRODUCTOS:\n");
        for (int i = 0; i < productos.size(); i++) {
            Producto producto = productos.get(i);
            resumen.append(String.format("%d. %s\n", (i + 1), producto.toString()));
        }
        
        return resumen.toString();
    }

    /**
     * Inicializa el inventario con datos de prueba para demostración
     */
    private void inicializarInventarioConDatosPrueba() {
        // Agregar productos de ejemplo para pruebas
        inventario.agregarProducto(new Producto("laptop", 15, 1200.00));
        inventario.agregarProducto(new Producto("smartphone", 25, 800.00));
        inventario.agregarProducto(new Producto("camara", 8, 600.00));
        inventario.agregarProducto(new Producto("televisor", 12, 1500.00));
        inventario.agregarProducto(new Producto("tablet", 3, 400.00)); // Stock bajo
        inventario.agregarProducto(new Producto("auriculares", 0, 150.00)); // Agotado
    }

    /**
     * Obtiene la instancia del inventario (para casos especiales)
     * @return Instancia del inventario
     */
    public Inventario getInventario() {
        return inventario;
    }
}
