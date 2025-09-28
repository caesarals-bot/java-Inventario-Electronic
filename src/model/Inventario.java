package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase que gestiona el inventario de productos de Electronic SA.
 * Proporciona funcionalidades para agregar, buscar, eliminar productos
 * y aplicar descuentos según diferentes criterios.
 *
 * @author Electronic SA Development Team
 * @version 1.0
 */
public class Inventario {

    // Colección de productos en el inventario
    private List<Producto> productos;

    /**
     * Constructor que inicializa el inventario vacío
     */
    public Inventario() {
        this.productos = new ArrayList<>();
    }

    /**
     * Agrega un producto al inventario
     * @param producto Producto a agregar
     * @return true si se agregó exitosamente, false en caso contrario
     */
    public boolean agregarProducto(Producto producto) {
        // Guard clause - validación temprana
        if (producto == null) {
            return false;
        }

        return productos.add(producto);
    }

    /**
     * Busca un producto por tipo
     * @param tipo Tipo de producto a buscar
     * @return Producto encontrado o null si no existe
     */
    public Producto buscarProductoPorTipo(String tipo) {
        // Guard clause - validación de entrada
        if (tipo == null || tipo.trim().isEmpty()) {
            return null;
        }

        // Búsqueda en la colección
        for (Producto producto : productos) {
            if (producto.getTipo().equalsIgnoreCase(tipo.trim())) {
                return producto;
            }
        }

        return null; // No encontrado
    }

    /**
     * Elimina un producto del inventario por tipo
     * @param tipo Tipo de producto a eliminar
     * @return true si se eliminó, false si no se encontró
     */
    public boolean eliminarProducto(String tipo) {
        // Guard clause - validación de entrada
        if (tipo == null || tipo.trim().isEmpty()) {
            return false;
        }

        Producto producto = buscarProductoPorTipo(tipo);
        if (producto != null) {
            return productos.remove(producto);
        }

        return false;
    }

    /**
     * Obtiene todos los productos del inventario
     * @return Lista de productos (copia para evitar modificaciones externas)
     */
    public List<Producto> obtenerTodosLosProductos() {
        return new ArrayList<>(productos);
    }

    /**
     * Calcula el precio con descuento según el tipo de producto
     * Utiliza switch-case para diferentes tipos de descuento
     * @param producto Producto al que aplicar descuento
     * @return Precio con descuento aplicado
     */
    public double calcularPrecioConDescuento(Producto producto) {
        // Guard clause - validación de entrada
        if (producto == null) {
            return 0.0;
        }

        double precioOriginal = producto.getPrecio();
        double descuento = 0.0;

        // Ejemplo de selección múltiple con switch-case
        switch (producto.getTipo().toLowerCase()) {
            case "laptop":
                descuento = 0.15; // 15% de descuento
                break;
            case "smartphone":
                descuento = 0.10; // 10% de descuento
                break;
            case "camara":
            case "camara digital":
                descuento = 0.12; // 12% de descuento
                break;
            case "televisor":
            case "tv":
                descuento = 0.08; // 8% de descuento
                break;
            default:
                descuento = 0.05; // 5% descuento general
                break;
        }

        // Solo aplicar descuento si el producto es elegible
        if (producto.esElegibleDescuento()) {
            return precioOriginal * (1 - descuento);
        }

        return precioOriginal;
    }

    /**
     * Obtiene productos con stock bajo (cantidad menor a 5)
     * Ejemplo de selección doble if-else
     * @return Lista de productos con stock bajo
     */
    public List<Producto> obtenerProductosStockBajo() {
        List<Producto> productosStockBajo = new ArrayList<>();

        for (Producto producto : productos) {
            // Ejemplo de selección doble if-else
            if (producto.getCantidad() < 5) {
                if (producto.getCantidad() == 0) {
                    // Producto agotado - prioridad alta
                    productosStockBajo.add(0, producto);
                } else {
                    // Stock bajo - agregar al final
                    productosStockBajo.add(producto);
                }
            }
        }

        return productosStockBajo;
    }

    /**
     * Obtiene productos destacados (precio alto)
     * @return Lista de productos destacados
     */
    public List<Producto> obtenerProductosDestacados() {
        List<Producto> destacados = new ArrayList<>();

        for (Producto producto : productos) {
            // Ejemplo de selección simple con if
            if (producto.esProductoDestacado()) {
                destacados.add(producto);
            }
        }

        return destacados;
    }

    /**
     * Verifica si existe un producto por tipo
     * Ejemplo de validación con if-else
     * @param tipo Tipo de producto a verificar
     * @return true si existe, false en caso contrario
     */
    public boolean existeProducto(String tipo) {
        // Guard clause - retorno rápido si no hay existencias
        if (productos.isEmpty()) {
            return false;
        }

        // Validación de existencia usando if-else
        if (tipo != null && !tipo.trim().isEmpty()) {
            return buscarProductoPorTipo(tipo) != null;
        } else {
            return false;
        }
    }

    /**
     * Obtiene el número total de productos en inventario
     * @return Cantidad total de productos
     */
    public int obtenerTotalProductos() {
        return productos.size();
    }

    /**
     * Calcula el valor total del inventario
     * @return Valor total de todos los productos
     */
    public double calcularValorTotalInventario() {
        double valorTotal = 0.0;

        for (Producto producto : productos) {
            valorTotal += producto.getPrecio() * producto.getCantidad();
        }

        return valorTotal;
    }

    /**
     * Representación en cadena del inventario
     * @return Información formateada del inventario
     */
    @Override
    public String toString() {
        return String.format("Inventario{totalProductos=%d, valorTotal=%.2f}",
                           obtenerTotalProductos(), calcularValorTotalInventario());
    }
}
