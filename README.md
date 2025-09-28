# 🏪 Sistema de Inventario Electronic SA

## 📋 Descripción del Proyecto

Sistema de gestión de inventario desarrollado en Java para Electronic SA, una empresa especializada en productos electrónicos. El sistema implementa el patrón arquitectónico **MVC (Model-View-Controller)** para gestionar eficientemente el inventario de productos como laptops, smartphones, cámaras digitales y televisores.

## 🎯 Objetivos

- **Optimizar el control de inventario** y mejorar la experiencia del cliente
- **Determinar disponibilidad y ubicación** precisa de productos
- **Implementar descuentos personalizados** según criterios específicos de compra
- **Proporcionar una solución integral** que mejore la eficiencia operativa

## 🏗️ Arquitectura del Sistema

### Patrón MVC Implementado

```
src/
├── Main.java                     # Punto de entrada de la aplicación
├── model/                        # Capa de Datos
│   ├── Producto.java            # Entidad producto con atributos y lógica
│   └── Inventario.java          # Gestión de colección de productos
├── controller/                   # Capa de Lógica de Negocio
│   └── InventarioController.java # Coordinación entre modelo y vista
└── view/                        # Capa de Presentación
    └── InventarioView.java      # Interfaz de usuario por consola
```

## ✨ Funcionalidades Principales

### 🔍 Gestión de Productos
- **Agregar productos** al inventario con validaciones
- **Buscar productos** por tipo/categoría
- **Eliminar productos** del inventario
- **Consultar inventario completo** con resumen detallado

### 💰 Sistema de Descuentos
- **Descuentos personalizados** por tipo de producto:
  - Laptops: 15%
  - Smartphones: 10%
  - Cámaras: 12%
  - Televisores: 8%
  - Otros productos: 5%

### 📊 Reportes y Análisis
- **Productos destacados** (precio > $1000)
- **Alertas de stock bajo** (cantidad < 5)
- **Productos agotados** (cantidad = 0)
- **Valor total del inventario**

### ⚡ Validaciones Robustas
- Validación de datos de entrada
- Manejo de errores con mensajes descriptivos
- Guard clauses para optimización de código

## 🚀 Instalación y Ejecución

### Prerrequisitos
- **Java JDK 8+** instalado
- **IDE Eclipse** (recomendado) o cualquier IDE Java
- **Terminal/CMD** para ejecución por línea de comandos

### Pasos de Instalación

1. **Clonar o descargar el proyecto**
   ```bash
   git clone [URL_DEL_REPOSITORIO]
   cd InventarioElectronicosMVC
   ```

2. **Importar en Eclipse**
   - File → Import → Existing Projects into Workspace
   - Seleccionar la carpeta del proyecto

3. **Compilar el proyecto**
   - En Eclipse: Project → Build Project
   - Por terminal: `javac -cp src src/Main.java`

4. **Ejecutar la aplicación**
   - En Eclipse: Botón derecho en `Main.java` → Run As → Java Application
   - Por terminal: `java -cp src Main`

## 🎮 Uso del Sistema

### Demostración Automática
Al ejecutar la aplicación, se mostrará automáticamente:
- Inventario inicial con productos de prueba
- Ejemplos de búsquedas y validaciones
- Cálculos de descuentos por categoría
- Reportes de productos destacados y stock bajo

### Modo Interactivo
Después de la demostración, podrás usar el menú interactivo:

```
📋 MENÚ PRINCIPAL
=================
1. 🔍 Buscar producto
2. ➕ Agregar producto
3. 💰 Calcular descuento
4. 🌟 Ver productos destacados
5. 📊 Reporte de stock bajo
6. 📋 Resumen del inventario
7. 🗑️ Eliminar producto
0. 🚪 Salir
```

## 🔧 Ejemplos de Uso

### Agregar un Producto
```java
// A través del controlador
controller.agregarProducto("laptop", 15, 1200.00);
// Resultado: "Producto 'laptop' agregado exitosamente al inventario."
```

### Calcular Descuento
```java
// Para una laptop (15% de descuento)
controller.calcularPrecioConDescuento("laptop");
// Resultado: Precio original: $1200.00 | Precio con descuento: $1020.00
```

### Buscar Producto
```java
controller.buscarProducto("smartphone");
// Resultado: "✅ Producto encontrado: Producto{tipo='smartphone', cantidad=25, precio=800.00}"
```

## 🎓 Conceptos de Programación Implementados

### Estructuras de Control
- **Selección Simple (if)**: Identificación de productos destacados
- **Selección Doble (if-else)**: Alertas de productos agotados vs. stock bajo
- **Selección Múltiple (switch-case)**: Descuentos personalizados por tipo
- **Guard Clauses**: Validaciones tempranas y retorno rápido

### Principios de Programación
- **Encapsulación**: Atributos privados con getters/setters
- **Separación de Responsabilidades**: Patrón MVC estricto
- **Principio de Responsabilidad Única**: Cada clase tiene una función específica
- **Validación de Datos**: Entrada robusta con manejo de errores

### Buenas Prácticas
- **Documentación JavaDoc** completa
- **Nombres descriptivos** de variables y métodos
- **Código modular y reutilizable**
- **Manejo de excepciones** apropiado

## 📊 Datos de Prueba Incluidos

El sistema incluye productos de ejemplo para facilitar las pruebas:

| Producto | Cantidad | Precio | Estado |
|----------|----------|--------|--------|
| Laptop | 15 | $1,200.00 | Normal |
| Smartphone | 25 | $800.00 | Normal |
| Cámara | 8 | $600.00 | Normal |
| Televisor | 12 | $1,500.00 | Destacado |
| Tablet | 3 | $400.00 | Stock Bajo |
| Auriculares | 0 | $150.00 | Agotado |

## 🛠️ Tecnologías Utilizadas

- **Java SE 8+**: Lenguaje de programación principal
- **Collections Framework**: ArrayList para gestión de productos
- **Scanner**: Entrada de datos por consola
- **StringBuilder**: Construcción eficiente de strings
- **Exception Handling**: Manejo robusto de errores

## 📈 Futuras Mejoras

- [ ] Persistencia de datos (archivos/base de datos)
- [ ] Interfaz gráfica con JavaFX o Swing
- [ ] Sistema de usuarios y autenticación
- [ ] Reportes en PDF/Excel
- [ ] API REST para integración web
- [ ] Descuentos por fidelidad de cliente
- [ ] Historial de transacciones

## 👥 Equipo de Desarrollo

- **Electronic SA Development Team**
- **Mentor Senior**: Cascade AI
- **Trainee Developer**: [Tu nombre]

## 📄 Licencia

Este proyecto fue desarrollado con fines educativos para Electronic SA.

## 📞 Soporte

Para preguntas o soporte técnico, contactar al equipo de desarrollo de Electronic SA.

---

**Versión**: 1.0  
**Fecha**: 2025  
**Estado**: Producción  

¡Gracias por usar el Sistema de Inventario Electronic SA! 🚀
