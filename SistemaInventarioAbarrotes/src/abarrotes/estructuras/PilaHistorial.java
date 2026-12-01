package abarrotes.estructuras;

public class PilaHistorial {
    private static class Nodo {
        String dato;
        Nodo siguiente;
        Nodo(String dato, Nodo siguiente) { this.dato = dato; this.siguiente = siguiente; }
    }

    private Nodo cima;
    private int tamanio;

    public void apilar(String operacion) {
        if (operacion == null || operacion.isBlank()) return;
        cima = new Nodo(operacion, cima);
        tamanio++;
    }

    public String desapilar() {
        if (cima == null) return null;
        String dato = cima.dato;
        cima = cima.siguiente;
        tamanio--;
        return dato;
    }

    public String consultarCima() { return cima == null ? null : cima.dato; }
    public boolean estaVacia() { return cima == null; }
    public int obtenerTamanio() { return tamanio; }

    public String[] obtenerHistorial() {
        String[] datos = new String[tamanio];
        Nodo actual = cima;
        int i = 0;
        while (actual != null) {
            datos[i++] = actual.dato;
            actual = actual.siguiente;
        }
        return datos;
    }
}
