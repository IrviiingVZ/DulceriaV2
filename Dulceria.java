import java.util.Scanner;

public class Dulceria {

    public static void main(String[] args) {
        //mismas estructuras en memoria 
        ListaProductos inventario = new ListaProductos();
        ColaVentas colaPedidos = new ColaVentas();
        Scanner sc = new Scanner(System.in);

        //cargamos 3 productos ya en el inventario 
        inventario.agregar(new Producto(101, "Paleta Payaso", 18.50, 25));
        inventario.agregar(new Producto(102, "Pulparindo", 7.00, 50));
        inventario.agregar(new Producto(103, "Mazapán", 8.50, 40));
        
        

        int opcion = 0;
        
        do {
            System.out.println("--- Bienvenido ---");
            System.out.println("1. Ver inventario");
            System.out.println("2. Ordenar por precio");
            System.out.println("3. Buscar producto por ID");
            System.out.println("4. Agregar nuevo producto");
            System.out.println("5. Surtir inventario");
            System.out.println("6. Registrar venta");
            System.out.println("7. Salir");
            System.out.print("Elige una opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ingresa un número válido.");
                continue;
            }

            switch (opcion) {
                case 1: //ver inventario
                    System.out.println("\n INVENTARIO ACTUAL");
                    for (Producto p : inventario.aArreglo()) {
                        System.out.println(p); // Usa automáticamente tu método toString()
                    }
                    break;

                case 2: //ordenar por precio
                    Producto[] ordenados = inventario.aArreglo();
                    Ordenamiento.quickSortPorPrecio(ordenados, 0, ordenados.length - 1);
                    System.out.println("\n INVENTARIO ORDENADO POR PRECIO");
                    for (Producto p : ordenados) {
                        System.out.println(p);
                    }
                    break;

                case 3://buscar producto por ID
                    System.out.print("ID a buscar: ");
                    int idBuscar = Integer.parseInt(sc.nextLine());
                    Producto encontrado = inventario.buscarPorId(idBuscar);
                    if (encontrado != null) {
                        System.out.println("Encontrado - " + encontrado);
                    } else {
                        System.out.println("No existe ese ID.");
                    }
                    break;

                case 4://agregar nuevo producto
                    System.out.print("Nuevo ID: ");
                    int nuevoId = Integer.parseInt(sc.nextLine());
                    if (inventario.buscarPorId(nuevoId) != null) {
                        System.out.println("Error: Ese ID ya está registrado.");
                        break;
                    }
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Precio: ");
                    double precio = Double.parseDouble(sc.nextLine());
                    System.out.print("Stock inicial: ");
                    int stock = Integer.parseInt(sc.nextLine());

                    inventario.agregar(new Producto(nuevoId, nombre, precio, stock));
                    System.out.println("Producto agregado.");
                    break;

                case 5://surtir inventario
                    System.out.print("ID a surtir: ");
                    int idSurtir = Integer.parseInt(sc.nextLine());
                    Producto pSurtir = inventario.buscarPorId(idSurtir);
                    if (pSurtir == null) {
                        System.out.println("Producto no encontrado.");
                        break;
                    }
                    System.out.print("Cantidad a agregar a " + pSurtir.getNombre() + ": ");
                    int cantSurtir = Integer.parseInt(sc.nextLine());
                    if (cantSurtir > 0) {
                        pSurtir.setStock(pSurtir.getStock() + cantSurtir);
                        System.out.println("Stock actualizado: " + pSurtir.getStock());
                    }
                    break;

                case 6://registrar venta
                    System.out.print("ID a vender: ");
                    int idVenta = Integer.parseInt(sc.nextLine());
                    Producto pVenta = inventario.buscarPorId(idVenta);
                    if (pVenta == null) {
                        System.out.println("Producto no encontrado.");
                        break;
                    }
                    System.out.print("Cantidad (" + pVenta.getNombre() + ", disponibles " + pVenta.getStock() + "): ");
                    int cantVenta = Integer.parseInt(sc.nextLine());
                    if (cantVenta > 0 && pVenta.getStock() >= cantVenta) {
                        pVenta.setStock(pVenta.getStock() - cantVenta);
                        double total = cantVenta * pVenta.getPrecio();
                        String ticket = cantVenta + "x " + pVenta.getNombre() + " ($" + String.format("%.2f", total) + ")";
                        colaPedidos.encolar(ticket);
                        System.out.println("Venta encolada: " + ticket);
                    } else {
                        System.out.println("Stock insuficiente o cantidad inválida.");
                    }
                    break;

                case 7://salimos del inventario 
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 7);

        sc.close();
    }
}