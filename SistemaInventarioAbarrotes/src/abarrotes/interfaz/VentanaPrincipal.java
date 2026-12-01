
package abarrotes.interfaz;

import abarrotes.modelo.Producto;
import abarrotes.servicio.Inventario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private final Inventario inventario = new Inventario();

    // Paleta de colores
    private final Color AZUL_OSCURO = new Color(25, 45, 75);
    private final Color AZUL = new Color(42, 105, 170);
    private final Color VERDE = new Color(35, 150, 110);
    private final Color ROJO = new Color(210, 75, 75);
    private final Color NARANJA = new Color(225, 145, 45);
    private final Color FONDO = new Color(242, 246, 250);
    private final Color BLANCO = Color.WHITE;
    private final Color TEXTO = new Color(45, 55, 70);

    private final DefaultTableModel modelo = new DefaultTableModel(
            new Object[]{"Código", "Nombre", "Categoría", "Precio", "Cantidad", "Stock mínimo"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    private final JTable tabla = new JTable(modelo);
    private final JTextField txtBusqueda = new JTextField(14);

    private final JComboBox<String> comboOrden = new JComboBox<>(
            new String[]{"Sin ordenar", "Nombre A-Z",
                    "Precio menor a mayor", "Cantidad menor a mayor"});

    public VentanaPrincipal() {
        setTitle("Sistema de Inventario - Tienda de Abarrotes");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 680);
        setMinimumSize(new Dimension(850, 550));
        getContentPane().setBackground(FONDO);
        setLocationRelativeTo(null);

        construirInterfaz();
        actualizarTabla(inventario.consultarProductos());
    }

    private void construirInterfaz() {

        setLayout(new BorderLayout(15, 15));

        // ================= ENCABEZADO =================

        JPanel encabezado = new JPanel(new BorderLayout(15, 5));
        encabezado.setBackground(AZUL_OSCURO);
        encabezado.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JPanel informacion = new JPanel();
        informacion.setLayout(new BoxLayout(informacion, BoxLayout.Y_AXIS));
        informacion.setBackground(AZUL_OSCURO);

        JLabel titulo = new JLabel("SISTEMA DE INVENTARIO");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 25));
        titulo.setForeground(BLANCO);

        JLabel subtitulo = new JLabel("TIENDA DE ABARROTES | Administración de productos");
        subtitulo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitulo.setForeground(new Color(190, 210, 230));

        informacion.add(titulo);
        informacion.add(Box.createVerticalStrut(6));
        informacion.add(subtitulo);

        encabezado.add(informacion, BorderLayout.WEST);

        // Búsqueda
        JPanel busqueda = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 5));
        busqueda.setBackground(AZUL_OSCURO);

        JLabel lblCodigo = new JLabel("Código:");
        lblCodigo.setForeground(BLANCO);
        lblCodigo.setFont(new Font("SansSerif", Font.BOLD, 13));

        txtBusqueda.setPreferredSize(new Dimension(150, 35));
        txtBusqueda.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtBusqueda.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 220, 230)),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)));

        JButton btnBuscar = crearBoton("Buscar", AZUL);
        JButton btnMostrar = crearBoton("Mostrar todos", VERDE);

        busqueda.add(lblCodigo);
        busqueda.add(txtBusqueda);
        busqueda.add(btnBuscar);
        busqueda.add(btnMostrar);

        encabezado.add(busqueda, BorderLayout.EAST);

        add(encabezado, BorderLayout.NORTH);

        // ================= TABLA =================

        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setBackground(BLANCO);
        panelTabla.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 228, 238)),
                BorderFactory.createEmptyBorder(12, 12, 12, 12)));

        JLabel lblProductos = new JLabel("  INVENTARIO DE PRODUCTOS");
        lblProductos.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblProductos.setForeground(AZUL_OSCURO);
        lblProductos.setBorder(BorderFactory.createEmptyBorder(5, 5, 15, 5));

        panelTabla.add(lblProductos, BorderLayout.NORTH);

        tabla.setRowHeight(35);
        tabla.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tabla.setForeground(TEXTO);
        tabla.setBackground(BLANCO);
        tabla.setSelectionBackground(new Color(205, 225, 245));
        tabla.setSelectionForeground(AZUL_OSCURO);
        tabla.setGridColor(new Color(230, 235, 240));
        tabla.setShowVerticalLines(false);
        tabla.setShowHorizontalLines(true);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setFillsViewportHeight(true);

        // Encabezados de la tabla
        JTableHeader header = tabla.getTableHeader();
        header.setBackground(AZUL_OSCURO);
        header.setForeground(BLANCO);
        header.setFont(new Font("SansSerif", Font.BOLD, 13));
        header.setPreferredSize(new Dimension(0, 40));
        header.setReorderingAllowed(false);

        // Filas alternadas
        DefaultTableCellRenderer renderizador = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {

                Component c = super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);

                if (!isSelected) {
                    c.setBackground(row % 2 == 0
                            ? BLANCO : new Color(240, 245, 250));
                    c.setForeground(TEXTO);
                }

                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                return c;
            }
        };

        for (int i = 0; i < tabla.getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i).setCellRenderer(renderizador);
        }

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(
                new Color(220, 228, 238)));
        scroll.getViewport().setBackground(BLANCO);

        panelTabla.add(scroll, BorderLayout.CENTER);

        JPanel contenedorCentro = new JPanel(new BorderLayout());
        contenedorCentro.setBackground(FONDO);
        contenedorCentro.setBorder(BorderFactory.createEmptyBorder(0, 20, 5, 20));
        contenedorCentro.add(panelTabla, BorderLayout.CENTER);

        add(contenedorCentro, BorderLayout.CENTER);

        // ================= PANEL INFERIOR =================

        JPanel inferior = new JPanel(new BorderLayout(10, 10));
        inferior.setBackground(FONDO);
        inferior.setBorder(BorderFactory.createEmptyBorder(5, 20, 18, 20));

        JLabel lblAcciones = new JLabel("  ACCIONES DEL INVENTARIO");
        lblAcciones.setFont(new Font("SansSerif", Font.BOLD, 14));
        lblAcciones.setForeground(AZUL_OSCURO);

        inferior.add(lblAcciones, BorderLayout.NORTH);

        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 5));
        acciones.setBackground(FONDO);

        JButton btnRegistrar = crearBoton(" + Registrar", VERDE);
        JButton btnModificar = crearBoton("Modificar", AZUL);
        JButton btnEliminar = crearBoton("Eliminar", ROJO);
        JButton btnEntrada = crearBoton("Agregar entrada", NARANJA);
        JButton btnProcesar = crearBoton("Procesar entrada", VERDE);
        JButton btnHistorial = crearBoton("Ver historial", AZUL_OSCURO);

        acciones.add(btnRegistrar);
        acciones.add(btnModificar);
        acciones.add(btnEliminar);

        JLabel lblOrdenar = new JLabel("Ordenar:");
        lblOrdenar.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblOrdenar.setForeground(TEXTO);

        acciones.add(lblOrdenar);

        comboOrden.setFont(new Font("SansSerif", Font.PLAIN, 12));
        comboOrden.setBackground(BLANCO);
        comboOrden.setPreferredSize(new Dimension(175, 35));

        acciones.add(comboOrden);
        acciones.add(btnEntrada);
        acciones.add(btnProcesar);
        acciones.add(btnHistorial);

        inferior.add(acciones, BorderLayout.CENTER);

        add(inferior, BorderLayout.SOUTH);

        // ================= EVENTOS =================

        btnRegistrar.addActionListener(e -> registrar());
        btnModificar.addActionListener(e -> modificar());
        btnEliminar.addActionListener(e -> eliminar());
        btnBuscar.addActionListener(e -> buscar());

        txtBusqueda.addActionListener(e -> buscar());

        btnMostrar.addActionListener(e ->
                actualizarTabla(inventario.consultarProductos()));

        comboOrden.addActionListener(e -> ordenar());

        btnEntrada.addActionListener(e -> agregarEntrada());
        btnProcesar.addActionListener(e -> procesarEntrada());
        btnHistorial.addActionListener(e -> mostrarHistorial());
    }

    // Método para diseñar los botones
    private JButton crearBoton(String texto, Color color) {

        JButton boton = new JButton(texto);

        boton.setFont(new Font("SansSerif", Font.BOLD, 12));
        boton.setForeground(BLANCO);
        boton.setBackground(color);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setOpaque(true);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        boton.setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));

        return boton;
    }

    // ================= REGISTRAR =================

    private void registrar() {

        JTextField codigo = new JTextField();
        JTextField nombre = new JTextField();
        JTextField categoria = new JTextField("Abarrotes");
        JTextField precio = new JTextField();
        JTextField cantidad = new JTextField();
        JTextField minimo = new JTextField("5");

        Object[] campos = {
                "Código:", codigo,
                "Nombre:", nombre,
                "Categoría:", categoria,
                "Precio:", precio,
                "Cantidad:", cantidad,
                "Stock mínimo:", minimo
        };

        if (JOptionPane.showConfirmDialog(this, campos,
                "Registrar producto", JOptionPane.OK_CANCEL_OPTION)
                != JOptionPane.OK_OPTION) return;

        try {
            Producto p = new Producto(
                    codigo.getText(), nombre.getText(), categoria.getText(),
                    Double.parseDouble(precio.getText().trim()),
                    Integer.parseInt(cantidad.getText().trim()),
                    Integer.parseInt(minimo.getText().trim()));

            if (!inventario.registrarProducto(p)) {
                JOptionPane.showMessageDialog(this,
                        "El código ya existe o el producto no es válido.");
                return;
            }

            actualizarTabla(inventario.consultarProductos());

            JOptionPane.showMessageDialog(this,
                    "Producto registrado correctamente.");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Precio y cantidades deben ser números válidos.");

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    // ================= MODIFICAR =================

    private void modificar() {

        Producto seleccionado = productoSeleccionado();
        if (seleccionado == null) return;

        JTextField nombre = new JTextField(seleccionado.getNombre());
        JTextField categoria = new JTextField(seleccionado.getCategoria());
        JTextField precio = new JTextField(String.valueOf(seleccionado.getPrecio()));
        JTextField cantidad = new JTextField(String.valueOf(seleccionado.getCantidad()));
        JTextField minimo = new JTextField(String.valueOf(seleccionado.getStockMinimo()));

        Object[] campos = {
                "Nombre:", nombre,
                "Categoría:", categoria,
                "Precio:", precio,
                "Cantidad:", cantidad,
                "Stock mínimo:", minimo
        };

        if (JOptionPane.showConfirmDialog(this, campos,
                "Modificar " + seleccionado.getCodigo(),
                JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) return;

        try {
            boolean ok = inventario.modificarProducto(
                    seleccionado.getCodigo(), nombre.getText(),
                    categoria.getText(),
                    Double.parseDouble(precio.getText().trim()),
                    Integer.parseInt(cantidad.getText().trim()),
                    Integer.parseInt(minimo.getText().trim()));

            if (ok) actualizarTabla(inventario.consultarProductos());

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Precio y cantidades deben ser números válidos.");

        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    // ================= ELIMINAR =================

    private void eliminar() {

        Producto p = productoSeleccionado();
        if (p == null) return;

        int r = JOptionPane.showConfirmDialog(this,
                "¿Eliminar " + p.getNombre() + "?",
                "Confirmar eliminación", JOptionPane.YES_NO_OPTION);

        if (r == JOptionPane.YES_OPTION
                && inventario.eliminarProducto(p.getCodigo())) {

            actualizarTabla(inventario.consultarProductos());
        }
    }

    // ================= BUSCAR =================

    private void buscar() {

        Producto p = inventario.buscarProducto(txtBusqueda.getText());

        if (p == null) {
            JOptionPane.showMessageDialog(this,
                    "No se encontró el producto.");
            return;
        }

        actualizarTabla(new Producto[]{p});
        tabla.setRowSelectionInterval(0, 0);
    }

    // ================= ORDENAR =================

    private void ordenar() {

        String opcion = (String) comboOrden.getSelectedItem();
        if (opcion == null) return;

        switch (opcion) {
            case "Nombre A-Z" ->
                    actualizarTabla(inventario.ordenarPorNombre());

            case "Precio menor a mayor" ->
                    actualizarTabla(inventario.ordenarPorPrecio());

            case "Cantidad menor a mayor" ->
                    actualizarTabla(inventario.ordenarPorCantidad());

            default ->
                    actualizarTabla(inventario.consultarProductos());
        }
    }

    // ================= AGREGAR ENTRADA =================

    private void agregarEntrada() {

        Producto p = productoSeleccionado();
        if (p == null) return;

        String valor = JOptionPane.showInputDialog(this,
                "Unidades que ingresarán para " + p.getNombre() + ":");

        if (valor == null) return;

        try {
            int unidades = Integer.parseInt(valor.trim());

            if (!inventario.registrarEntradaPendiente(p.getCodigo(), unidades)) {
                JOptionPane.showMessageDialog(this,
                        "No se pudo registrar la entrada. Verifica las unidades.");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Entrada agregada a la cola FIFO.");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Escribe un número entero válido.");
        }
    }

    // ================= PROCESAR ENTRADA =================

    private void procesarEntrada() {

        String entrada = inventario.procesarSiguienteEntrada();

        if (entrada == null) {
            JOptionPane.showMessageDialog(this,
                    "No hay entradas pendientes.");
        } else {
            JOptionPane.showMessageDialog(this,
                    "Entrada procesada: " + entrada);

            actualizarTabla(inventario.consultarProductos());
        }
    }

    // ================= HISTORIAL =================

    private void mostrarHistorial() {

        String[] historial = inventario.consultarHistorial();

        JOptionPane.showMessageDialog(this,
                historial.length == 0
                        ? "No hay operaciones registradas."
                        : String.join("\n", historial),
                "Historial (más reciente primero)",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // ================= PRODUCTO SELECCIONADO =================

    private Producto productoSeleccionado() {

        int fila = tabla.getSelectedRow();

        if (fila < 0) {
            JOptionPane.showMessageDialog(this,
                    "Selecciona un producto de la tabla.");
            return null;
        }

        String codigo = String.valueOf(modelo.getValueAt(fila, 0));

        Producto p = inventario.buscarProducto(codigo);

        if (p == null) {
            JOptionPane.showMessageDialog(this,
                    "El producto ya no existe.");
        }

        return p;
    }

    // ================= ACTUALIZAR TABLA =================

    private void actualizarTabla(Producto[] productos) {

        modelo.setRowCount(0);

        for (Producto p : productos) {
            modelo.addRow(new Object[]{
                    p.getCodigo(),
                    p.getNombre(),
                    p.getCategoria(),
                    String.format("$%.2f", p.getPrecio()),
                    p.getCantidad(),
                    p.getStockMinimo()
            });
        }
    }

    // ================= MAIN =================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
                new VentanaPrincipal().setVisible(true));
    }
}
