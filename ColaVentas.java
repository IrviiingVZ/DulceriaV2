public class ColaVentas {
    //aqui solamente guarda la venta 
    private class NodoVenta {
        String detalleVenta;
        NodoVenta siguiente;

        public NodoVenta(String detalleVenta) {
            this.detalleVenta = detalleVenta;
            this.siguiente = null;
        }
    }

    private NodoVenta frente;
    private NodoVenta fin;

    public ColaVentas() {
        this.frente = null;
        this.fin = null;
    }

    //queue agrega el pedido al final de la cola 
    public void encolar(String detalleVenta) {
        NodoVenta nuevo = new NodoVenta(detalleVenta);

        if (fin == null) {
            frente = nuevo;
            fin = nuevo;
        } else {
            fin.siguiente = nuevo;
            fin = nuevo;
        }
    }

    //atendemos la primer cola 
    public String desencolar() {
        
        if (frente == null) {
            return null;
        }

        String ventaAtendida = frente.detalleVenta;
        frente = frente.siguiente;

        if (frente == null) {
            fin = null;
        }
        return ventaAtendida;
    }
}