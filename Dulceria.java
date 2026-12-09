import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Dulceria extends JFrame {

    private ListaProductos inventario;
    private ColaVentas colaPedidos;

    //visualzacion de la tabla con los productos
    private JTable tablaInventario;
    private DefaultTableModel modeloTabla;
    private JTextArea areaColaVentas;

    public Dulceria() {
        inventario = new ListaProductos();
        colaPedidos = new ColaVentas();
        cargarDatosIniciales();

       
        setTitle("Dulcería");
        setSize(850, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 
        setLayout(new BorderLayout(10, 10));

        //botones 
        JPanel panelBotones = new JPanel(new GridLayout(2, 4, 8, 8));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));

        JButton btnVerNormal = new JButton("Ver Inventario");
        JButton btnOrdenarPrecio = new JButton("Ordenar Precio");
        JButton btnBuscar = new JButton("Buscar ID");
        JButton btnAgregar = new JButton("Nuevo Producto");
        JButton btnSurtir = new JButton("Surtir");
        JButton btnVender = new JButton("Registrar Venta");
        JButton btnDespachar = new JButton("Despachar Venta");

        panelBotones.add(btnVerNormal);
        panelBotones.add(btnOrdenarPrecio);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnAgregar);
        panelBotones.add(btnSurtir);
        panelBotones.add(btnVender);
        panelBotones.add(btnDespachar);

        add(panelBotones, BorderLayout.NORTH);

        //panel principal a la izquierda la tabla de productos y a la derecha la cola de ventas
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(520);
        splitPane.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        //izquiserda: para mostrar el inventario
        String[] columnas = {"ID", "Producto", "Precio ($)", "Stock"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };
        tablaInventario = new JTable(modeloTabla);
        JScrollPane scrollTabla = new JScrollPane(tablaInventario);
        scrollTabla.setBorder(BorderFactory.createTitledBorder("Inventario (Lista Enlazada Simple)"));

        //derecha para mostrar la cola de ventas
        areaColaVentas = new JTextArea();
        areaColaVentas.setEditable(false);
        areaColaVentas.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scrollCola = new JScrollPane(areaColaVentas);
        scrollCola.setBorder(BorderFactory.createTitledBorder("Cola de Ventas Pendientes"));

        splitPane.setLeftComponent(scrollTabla);
        splitPane.setRightComponent(scrollCola);
        add(splitPane, BorderLayout.CENTER);

        //acciones de botones

        //mostrar inventario recorriendo la lista enlazada
        btnVerNormal.addActionListener(e -> actualizarTablaNormal());

        //aqui ordenamos con QuickSort
        btnOrdenarPrecio.addActionListener(e -> {
            Producto[] arreglo = inventario.aArreglo();
            Ordenamiento.quickSortPorPrecio(arreglo, 0, arreglo.length - 1);
            llenarTablaDesdeArreglo(arreglo);
            JOptionPane.showMessageDialog(this, "Tabla ordenada de menor a mayor precio.");
        });

        // aqui realizamos la busqueda recursiva por el ID
        btnBuscar.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(this, "Ingresa el ID del dulce a buscar:");
            if (input == null || input.isEmpty()) return;
            try {
                int id = Integer.parseInt(input);
                Producto p = inventario.buscarPorId(id); // Llama a la búsqueda recursiva
                if (p != null) {
                    JOptionPane.showMessageDialog(this, "Producto encontrado:\n" + p);
                } else {
                    JOptionPane.showMessageDialog(this, "No existe un producto con el ID " + id, "Sin resultados", JOptionPane.WARNING_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ingresa un número válido.");
            }
        });

        //agregarmos nuevo nodo a la lista
        btnAgregar.addActionListener(e -> {
            try {
                String idStr = JOptionPane.showInputDialog(this, "ID del nuevo producto:");
                if (idStr == null) return;
                int id = Integer.parseInt(idStr);

                if (inventario.buscarPorId(id) != null) {
                    JOptionPane.showMessageDialog(this, "Ya existe un producto con ese ID.");
                    return;
                }

                String nombre = JOptionPane.showInputDialog(this, "Nombre del dulce:");
                if (nombre == null || nombre.trim().isEmpty()) return;

                double precio = Double.parseDouble(JOptionPane.showInputDialog(this, "Precio:"));
                int stock = Integer.parseInt(JOptionPane.showInputDialog(this, "Stock inicial:"));

                inventario.agregar(new Producto(id, nombre, precio, stock));
                actualizarTablaNormal();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Datos inválidos. Verifica los números.");
            }
        });

        //metodo para surtir los productos
        btnSurtir.addActionListener(e -> {
            try {
                String idStr = JOptionPane.showInputDialog(this, "ID del producto a surtir:");
                if (idStr == null) return;
                int id = Integer.parseInt(idStr);

                Producto p = inventario.buscarPorId(id);
                if (p != null) {
                    int cantidad = Integer.parseInt(JOptionPane.showInputDialog(this, "Cantidad comprada para " + p.getNombre() + ":"));
                    if (cantidad > 0) {
                        p.setStock(p.getStock() + cantidad);
                        actualizarTablaNormal();
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Producto no encontrado.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Ingresa valores numéricos válidos.");
            }
        });

        //aqui registraremos las ventas y se pondran en la cola
        btnVender.addActionListener(e -> {
            try {
                String idStr = JOptionPane.showInputDialog(this, "ID del producto a vender:");
                if (idStr == null) return;
                int id = Integer.parseInt(idStr);

                Producto p = inventario.buscarPorId(id);
                if (p != null) {
                    int cant = Integer.parseInt(JOptionPane.showInputDialog(this, "Cantidad a vender (Disponible: " + p.getStock() + "):"));
                    if (cant > 0 && p.getStock() >= cant) {
                        p.setStock(p.getStock() - cant);
                        double total = cant * p.getPrecio();
                        String ticket = cant + "x " + p.getNombre() + " ($" + String.format("%.2f", total) + ")";
                        colaPedidos.encolar(ticket);
                        actualizarTablaNormal();
                        actualizarVistaCola();
                    } else {
                        JOptionPane.showMessageDialog(this, "Stock insuficiente o cantidad inválida.");
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Producto no encontrado.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Ingresa valores numéricos válidos.");
            }
        });

        // sale la venta y se muestra 
        btnDespachar.addActionListener(e -> {
            String atendido = colaPedidos.desencolar();
            if (atendido != null) {
                actualizarVistaCola();
                JOptionPane.showMessageDialog(this, "Pedido despachado:\n" + atendido);
            } else {
                JOptionPane.showMessageDialog(this, "No hay pedidos pendientes en la cola.");
            }
        });

        
        actualizarTablaNormal();
        actualizarVistaCola();
    }

    //empezamos a llenar la tabla con la lista enlazada
    private void actualizarTablaNormal() {
        llenarTablaDesdeArreglo(inventario.aArreglo());
    }

    private void llenarTablaDesdeArreglo(Producto[] productos) {
        modeloTabla.setRowCount(0); // Limpiar tabla
        for (Producto p : productos) {
            Object[] fila = {p.getId(), p.getNombre(), String.format("%.2f", p.getPrecio()), p.getStock()};
            modeloTabla.addRow(fila);
        }
    }

    //se muestra la cola
    private void actualizarVistaCola() {
        ColaVentas aux = new ColaVentas();
        StringBuilder sb = new StringBuilder();
        int turno = 1;

        String actual = colaPedidos.desencolar();
        while (actual != null) {
            sb.append(turno).append(". ").append(actual).append("\n");
            aux.encolar(actual);
            turno++;
            actual = colaPedidos.desencolar();
        }

        //regresan los elementos a la cola original
        String regreso = aux.desencolar();
        while (regreso != null) {
            colaPedidos.encolar(regreso);
            regreso = aux.desencolar();
        }

        if (sb.length() == 0) {
            areaColaVentas.setText("Sin pedidos pendientes.");
        } else {
            areaColaVentas.setText(sb.toString());
        }
    }

    private void cargarDatosIniciales() {
        inventario.agregar(new Producto(101, "Paleta Payaso", 18.50, 25));
        inventario.agregar(new Producto(102, "Pulparindo", 7.00, 50));
        inventario.agregar(new Producto(103, "Mazapan De la Rosa", 8.50, 40));
        inventario.agregar(new Producto(104, "Carlos V", 15.00, 30));
        inventario.agregar(new Producto(105, "Picafresa", 35.00, 15));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Dulceria().setVisible(true);
        });
    }
}