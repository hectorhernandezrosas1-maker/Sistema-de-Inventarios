package abarrotes.estructuras;

public class ColaEntradas {
    private static class Nodo {
        String dato;
        Nodo siguiente;
        Nodo(String dato) { this.dato = dato; }
    }

    private Nodo frente;
    private Nodo finalCola;
    private int tamanio;

    public boolean encolar(String entrada) {
        if (entrada == null || entrada.isBlank()) return false;
        Nodo nuevo = new Nodo(entrada.trim());
        if (finalCola == null) frente = finalCola = nuevo;
        else {
            finalCola.siguiente = nuevo;
            finalCola = nuevo;
        }
        tamanio++;
        return true;
    }

    public String desencolar() {
        if (frente == null) return null;
        String dato = frente.dato;
        frente = frente.siguiente;
        tamanio--;
        if (frente == null) finalCola = null;
        return dato;
    }

    public String consultarFrente() { return frente == null ? null : frente.dato; }
    public boolean estaVacia() { return frente == null; }
    public int obtenerTamanio() { return tamanio; }

    public String[] obtenerTodos() {
        String[] datos = new String[tamanio];
        Nodo actual = frente;
        int i = 0;
        while (actual != null) {
            datos[i++] = actual.dato;
            actual = actual.siguiente;
        }
        return datos;
    }
}
