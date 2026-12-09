public class NodoProducto {
    Producto dato;
    NodoProducto siguiente;

    public NodoProducto(Producto dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}
//generamos nuestra lista enlazada de productos