package abarrotes.algoritmos;

import abarrotes.modelo.Producto;

public final class Busqueda {
    private Busqueda() {}

    public static Producto buscarPorCodigo(Producto[] productos, String codigo) {
        if (productos == null || codigo == null || codigo.isBlank()) return null;
        for (Producto producto : productos)
            if (producto != null && producto.getCodigo().equalsIgnoreCase(codigo.trim()))
                return producto;
        return null;
    }
}
