/**
 * Clase principal para inicializar el Sistema de Inventario Electronic SA.
 * Punto de entrada de la aplicación que sigue el patrón MVC.
 *
 * @author Electronic SA Development Team
 * @version 1.0
 */
public class Main {

    /**
     * Método principal que inicia la aplicación
     * @param args Argumentos de línea de comandos
     */
    public static void main(String[] args) {
        // Mostrar información de inicio
        System.out.println("🏪 ===== SISTEMA DE INVENTARIO ELECTRONIC SA =====");
        System.out.println("📱 Gestión de Productos Electrónicos");
        System.out.println("==================================================\n");

        // Inicializar y ejecutar la aplicación
        try {
            view.InventarioView aplicacion = new view.InventarioView();
            aplicacion.iniciarAplicacion();
        } catch (Exception e) {
            System.err.println("❌ Error al iniciar la aplicación: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
