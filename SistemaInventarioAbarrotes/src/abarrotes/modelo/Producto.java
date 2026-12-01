package abarrotes.modelo;

public class Producto {
    private final String codigo;
    private String nombre;
    private String categoria;
    private double precio;
    private int cantidad;
    private int stockMinimo;

    public Producto(String codigo, String nombre, String categoria,
                    double precio, int cantidad, int stockMinimo) {
        if (codigo == null || codigo.isBlank()) throw new IllegalArgumentException("El código es obligatorio.");
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("El nombre es obligatorio.");
        if (categoria == null || categoria.isBlank()) throw new IllegalArgumentException("La categoría es obligatoria.");
        if (precio < 0 || cantidad < 0 || stockMinimo < 0) throw new IllegalArgumentException("Precio y cantidades no pueden ser negativos.");
        this.codigo = codigo.trim();
        this.nombre = nombre.trim();
        this.categoria = categoria.trim();
        this.precio = precio;
        this.cantidad = cantidad;
        this.stockMinimo = stockMinimo;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public double getPrecio() { return precio; }
    public int getCantidad() { return cantidad; }
    public int getStockMinimo() { return stockMinimo; }

    public void actualizar(String nombre, String categoria, double precio, int cantidad, int stockMinimo) {
        if (nombre == null || nombre.isBlank() || categoria == null || categoria.isBlank())
            throw new IllegalArgumentException("Nombre y categoría son obligatorios.");
        if (precio < 0 || cantidad < 0 || stockMinimo < 0)
            throw new IllegalArgumentException("Precio y cantidades no pueden ser negativos.");
        this.nombre = nombre.trim();
        this.categoria = categoria.trim();
        this.precio = precio;
        this.cantidad = cantidad;
        this.stockMinimo = stockMinimo;
    }

    public void agregarExistencias(int unidades) {
        if (unidades <= 0) throw new IllegalArgumentException("Las unidades deben ser mayores que cero.");
        cantidad += unidades;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " (" + cantidad + ")";
    }
}
