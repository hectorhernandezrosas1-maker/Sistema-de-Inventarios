package abarrotes.servicio;

import abarrotes.algoritmos.Busqueda;
import abarrotes.algoritmos.Ordenamiento;
import abarrotes.estructuras.ColaEntradas;
import abarrotes.estructuras.ListaProductos;
import abarrotes.estructuras.PilaHistorial;
import abarrotes.modelo.Producto;

public class Inventario {
    private final ListaProductos listaProductos = new ListaProductos();
    private final PilaHistorial historial = new PilaHistorial();
    private final ColaEntradas colaEntradas = new ColaEntradas();

    public boolean registrarProducto(Producto producto) {
        boolean ok = listaProductos.insertar(producto);
        if (ok) historial.apilar("Registro: " + producto.getCodigo() + " - " + producto.getNombre());
        return ok;
    }

    public Producto[] consultarProductos() { return listaProductos.obtenerTodos(); }

    public Producto buscarProducto(String codigo) {
        return Busqueda.buscarPorCodigo(listaProductos.obtenerTodos(), codigo);
    }

    public boolean modificarProducto(String codigo, String nombre, String categoria,
                                     double precio, int cantidad, int stockMinimo) {
        boolean ok = listaProductos.modificar(codigo, nombre, categoria, precio, cantidad, stockMinimo);
        if (ok) historial.apilar("Modificación: " + codigo);
        return ok;
    }

    public boolean eliminarProducto(String codigo) {
        boolean ok = listaProductos.eliminar(codigo);
        if (ok) historial.apilar("Eliminación: " + codigo);
        return ok;
    }

    public Producto[] ordenarPorNombre() {
        Producto[] p = consultarProductos();
        Ordenamiento.ordenarPorNombre(p);
        return p;
    }

    public Producto[] ordenarPorPrecio() {
        Producto[] p = consultarProductos();
        Ordenamiento.ordenarPorPrecio(p);
        return p;
    }

    public Producto[] ordenarPorCantidad() {
        Producto[] p = consultarProductos();
        Ordenamiento.ordenarPorCantidad(p);
        return p;
    }

    public boolean registrarEntradaPendiente(String codigo, int unidades) {
        Producto p = buscarProducto(codigo);
        if (p == null || unidades <= 0) return false;
        boolean ok = colaEntradas.encolar(codigo.trim() + "|" + unidades);
        if (ok) historial.apilar("Entrada pendiente: " + codigo + ", unidades: " + unidades);
        return ok;
    }

    public String[] consultarEntradasPendientes() { return colaEntradas.obtenerTodos(); }

    public String procesarSiguienteEntrada() {
        String entrada = colaEntradas.desencolar();
        if (entrada == null) return null;
        String[] partes = entrada.split("\\|", 2);
        String codigo = partes[0];
        int unidades = Integer.parseInt(partes[1]);
        Producto p = buscarProducto(codigo);
        if (p != null) {
            p.agregarExistencias(unidades);
            historial.apilar("Entrada procesada: " + codigo + ", +" + unidades);
        }
        return entrada;
    }

    public String[] consultarHistorial() { return historial.obtenerHistorial(); }
    public int obtenerCantidadProductos() { return listaProductos.obtenerTamanio(); }
    public int obtenerCantidadEntradas() { return colaEntradas.obtenerTamanio(); }
}
