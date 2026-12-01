SISTEMA DE INVENTARIO - TIENDA DE ABARROTES
Java 21 + IntelliJ IDEA Community + Java Swing

CONTENIDO
- Producto: modelo de producto con atributos privados y validaciones.
- ListaProductos: lista simplemente enlazada implementada manualmente.
- PilaHistorial: pila enlazada LIFO.
- ColaEntradas: cola enlazada FIFO.
- Ordenamiento: Bubble Sort por nombre, precio y cantidad.
- Busqueda: búsqueda secuencial por código.
- Inventario: capa que coordina las estructuras y algoritmos.
- VentanaPrincipal: interfaz Swing con altas, consultas, cambios, bajas,
  búsqueda, ordenamiento, historial y entradas pendientes.

ABRIR EN INTELLIJ
1. Descomprime el ZIP.
2. IntelliJ: File > Open y selecciona la carpeta SistemaInventarioAbarrotes.
3. Configura Project SDK en Java 21.
4. Abre src/abarrotes/interfaz/VentanaPrincipal.java.
5. Ejecuta el método main.

NOTAS
- Los datos se mantienen en memoria mientras la aplicación está abierta.
  Al cerrar el programa, los datos se pierden. No se ha agregado persistencia
  en archivos ni base de datos porque no estaba en los requisitos iniciales.
- Las entradas se agregan a la cola FIFO y al procesarlas actualizan las
  existencias del producto correspondiente.
- El ordenamiento se aplica a una copia en arreglo para mostrar los resultados;
  no cambia el orden interno de la lista enlazada.
