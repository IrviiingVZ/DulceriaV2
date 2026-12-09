public class ListaProductos {
    private NodoProducto inicio;
    private int tamano;

    public ListaProductos() {
        this.inicio = null;
        this.tamano = 0;
    }

    //agregamos un producto al final de la lista
    public void agregar(Producto producto) {
        NodoProducto nuevo = new NodoProducto(producto);

        if (inicio == null) {
            inicio = nuevo;
        } else {
            NodoProducto actual = inicio;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        tamano++;
    }

    //metodo publico que inicia la búsqueda recursiva por ID
    public Producto buscarPorId(int id) {
        return buscarRecursivo(inicio, id);
    }

    // buscamos usando recursividad
    private Producto buscarRecursivo(NodoProducto actual, int id) {
        //llegamos al final de la lista y no hay disponibilidad 
        if (actual == null) {
            return null;
        }
        //encontramos el producto
        if (actual.dato.getId() == id) {
            return actual.dato;
        }
        //llamada recursiva al siguiente nodo
        return buscarRecursivo(actual.siguiente, id);
    }

    //pasa la lista enlazada a un arreglo para poder aplicar QuickSort o llenar la tabla
    public Producto[] aArreglo() {
        Producto[] arreglo = new Producto[tamano];
        NodoProducto actual = inicio;
        int i = 0;

        while (actual != null) {
            arreglo[i] = actual.dato;
            actual = actual.siguiente;
            i++;
        }
        return arreglo;
    }
}