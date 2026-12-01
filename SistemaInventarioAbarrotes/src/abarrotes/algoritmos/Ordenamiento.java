package abarrotes.algoritmos;

import abarrotes.modelo.Producto;

public final class Ordenamiento {
    private Ordenamiento() {}

    public static void ordenarPorNombre(Producto[] productos) {
        for (int i = 0; i < productos.length - 1; i++)
            for (int j = 0; j < productos.length - 1 - i; j++)
                if (productos[j].getNombre().compareToIgnoreCase(productos[j + 1].getNombre()) > 0)
                    intercambiar(productos, j, j + 1);
    }

    public static void ordenarPorPrecio(Producto[] productos) {
        for (int i = 0; i < productos.length - 1; i++)
            for (int j = 0; j < productos.length - 1 - i; j++)
                if (productos[j].getPrecio() > productos[j + 1].getPrecio())
                    intercambiar(productos, j, j + 1);
    }

    public static void ordenarPorCantidad(Producto[] productos) {
        for (int i = 0; i < productos.length - 1; i++)
            for (int j = 0; j < productos.length - 1 - i; j++)
                if (productos[j].getCantidad() > productos[j + 1].getCantidad())
                    intercambiar(productos, j, j + 1);
    }

    private static void intercambiar(Producto[] p, int a, int b) {
        Producto auxiliar = p[a];
        p[a] = p[b];
        p[b] = auxiliar;
    }
}
