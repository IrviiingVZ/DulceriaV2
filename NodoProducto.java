//generamso nuestra clase nodo producto
public class NodoProducto {
    Producto dato; //dulce
    NodoProducto siguiente;//donde viene el producto siguiente

    public NodoProducto(Producto dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}
