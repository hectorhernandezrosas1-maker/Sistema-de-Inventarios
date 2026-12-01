package abarrotes.estructuras;

import abarrotes.modelo.Producto;

public class ListaProductos {
    private static class Nodo {
        Producto dato;
        Nodo siguiente;
        Nodo(Producto dato) { this.dato = dato; }
    }

    private Nodo cabeza;
    private int tamanio;

    public boolean insertar(Producto producto) {
        if (producto == null || buscar(producto.getCodigo()) != null) return false;
        Nodo nuevo = new Nodo(producto);
        if (cabeza == null) cabeza = nuevo;
        else {
            Nodo actual = cabeza;
            while (actual.siguiente != null) actual = actual.siguiente;
            actual.siguiente = nuevo;
        }
        tamanio++;
        return true;
    }

    public Producto buscar(String codigo) {
        if (codigo == null) return null;
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.dato.getCodigo().equalsIgnoreCase(codigo.trim())) return actual.dato;
            actual = actual.siguiente;
        }
        return null;
    }

    public boolean modificar(String codigo, String nombre, String categoria,
                              double precio, int cantidad, int stockMinimo) {
        Producto p = buscar(codigo);
        if (p == null) return false;
        p.actualizar(nombre, categoria, precio, cantidad, stockMinimo);
        return true;
    }

    public boolean eliminar(String codigo) {
        if (codigo == null || cabeza == null) return false;
        if (cabeza.dato.getCodigo().equalsIgnoreCase(codigo.trim())) {
            cabeza = cabeza.siguiente;
            tamanio--;
            return true;
        }
        Nodo anterior = cabeza;
        Nodo actual = cabeza.siguiente;
        while (actual != null) {
            if (actual.dato.getCodigo().equalsIgnoreCase(codigo.trim())) {
                anterior.siguiente = actual.siguiente;
                tamanio--;
                return true;
            }
            anterior = actual;
            actual = actual.siguiente;
        }
        return false;
    }

    public Producto[] obtenerTodos() {
        Producto[] resultado = new Producto[tamanio];
        Nodo actual = cabeza;
        int i = 0;
        while (actual != null) {
            resultado[i++] = actual.dato;
            actual = actual.siguiente;
        }
        return resultado;
    }

    public int obtenerTamanio() { return tamanio; }
    public boolean estaVacia() { return tamanio == 0; }
}
