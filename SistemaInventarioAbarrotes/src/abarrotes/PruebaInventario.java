package abarrotes;

import abarrotes.modelo.Producto;
import abarrotes.servicio.Inventario;

public class PruebaInventario {
    public static void main(String[] args) {
        Inventario inv = new Inventario();
        inv.registrarProducto(new Producto("P001", "Arroz", "Abarrotes", 25.5, 10, 3));
        inv.registrarProducto(new Producto("P002", "Frijol", "Abarrotes", 32.0, 8, 2));
        System.out.println("Productos registrados: " + inv.obtenerCantidadProductos());
        System.out.println("Búsqueda P002: " + inv.buscarProducto("P002"));
        inv.registrarEntradaPendiente("P001", 5);
        inv.procesarSiguienteEntrada();
        System.out.println("Existencias P001 tras entrada: " + inv.buscarProducto("P001").getCantidad());
        System.out.println("Prueba terminada.");
    }
}
