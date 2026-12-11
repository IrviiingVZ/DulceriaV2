public class Ordenamiento {
    //usamos QuickSort para ordenar productos de menor a mayor precio
    public static void quickSortPorPrecio(Producto[] arreglo, int inicio, int fin) {
        //aqui se detiene la recursividad cuando el inicio es mayor o igual al fin
        if (inicio >= fin) {
            return;
        }

        int indicePivote = particionar(arreglo, inicio, fin);

        //las recursivas 
        quickSortPorPrecio(arreglo, inicio, indicePivote - 1);
        quickSortPorPrecio(arreglo, indicePivote + 1, fin);
    }

    //partimos el arreglo en dos partes, menores a la izq mayores a la der 
    private static int particionar(Producto[] arreglo, int inicio, int fin) {
        double pivote = arreglo[fin].getPrecio();
        int i = inicio - 1; //doble recursividad 

    //busca los elementos menores o iguales al pivote y los movemos a la izquierda
        for (int j = inicio; j < fin; j++) {
            if (arreglo[j].getPrecio() <= pivote) {//
                i++;
                Producto temp = arreglo[i];
                arreglo[i] = arreglo[j];
                arreglo[j] = temp;
            }
        }
    //acomodamos el pivote en su posición correcta
        Producto temp = arreglo[i + 1]; //acomoda de 
        arreglo[i + 1] = arreglo[fin];
        arreglo[fin] = temp;

        return i + 1;
    }
}