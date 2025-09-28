package model;

/**
 * Clase que representa un producto en el inventario de Electronic SA.
 * Contiene información sobre tipo, cantidad, precio y lógica para descuentos.
 *
 * @author Electronic SA Development Team
 * @version 1.0
 */
public class Producto {

    // Atributos principales del producto
    private String tipo;           // Tipo/categoría del producto (laptop, smartphone, etc.)
    private int cantidad;          // Cantidad disponible en inventario
    private double precio;         // Precio unitario del producto

    /**
     * Constructor por defecto
     */
    public Producto() {
        this.tipo = "";
        this.cantidad = 0;
        this.precio = 0.0;
    }

    /**
     * Constructor con parámetros
     * @param tipo Tipo/categoría del producto
     * @param cantidad Cantidad disponible
     * @param precio Precio unitario
     */
    public Producto(String tipo, int cantidad, double precio) {
        this.tipo = tipo;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    // Getters
    /**
     * Obtiene el tipo/categoría del producto
     * @return tipo del producto
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * Obtiene la cantidad disponible
     * @return cantidad en inventario
     */
    public int getCantidad() {
        return cantidad;
    }

    /**
     * Obtiene el precio unitario
     * @return precio del producto
     */
    public double getPrecio() {
        return precio;
    }

    // Setters
    /**
     * Establece el tipo/categoría del producto
     * @param tipo nuevo tipo del producto
     */
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    /**
     * Establece la cantidad disponible
     * @param cantidad nueva cantidad
     */
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    /**
     * Establece el precio unitario
     * @param precio nuevo precio
     */
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    /**
     * Determina si el producto es elegible para descuento
     * Criterios: precio mayor a $500 y cantidad mayor a 10 unidades
     * @return true si es elegible para descuento, false en caso contrario
     */
    public boolean esElegibleDescuento() {
        // Ejemplo de selección simple con if
        if (precio > 500.0 && cantidad > 10) {
            return true;
        }
        return false;
    }

    /**
     * Verifica si el producto está agotado
     * @return true si la cantidad es 0, false en caso contrario
     */
    public boolean estaAgotado() {
        return cantidad == 0;
    }

    /**
     * Verifica si es un producto destacado (precio alto)
     * @return true si el precio es mayor a $1000, false en caso contrario
     */
    public boolean esProductoDestacado() {
        // Ejemplo de selección simple con if
        if (precio > 1000.0) {
            return true;
        }
        return false;
    }

    /**
     * Representación en cadena del producto con formato amigable
     * @return información formateada del producto para mostrar al usuario
     */
    @Override
    public String toString() {
        return String.format("%s - Cantidad: %d unidades - Precio: $%.2f", 
                           tipo.toUpperCase(), cantidad, precio);
    }
}
