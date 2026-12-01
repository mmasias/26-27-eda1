public class Lista {
    private Nodo cabeza;
    private int cantidad;

    public Lista() {
        this.cabeza = null;
        this.cantidad = 0;
    }

    public boolean estaVacia() {
        return cantidad == 0;
    }

    public int obtenerCantidad() {
        return cantidad;
    }

    public void agregarAlFinal(Objecto dato) {
        Nodo nuevoNodo = new Nodo(dato);
        if (cabeza == null) {
            cabeza = nuevoNodo;
        } else {
            Nodo nodoActual = cabeza;
            while (nodoActual.obtenerSiguiente() != null) {
                nodoActual = nodoActual.obtenerSiguiente();
            }
            nodoActual.establecerSiguiente(nuevoNodo);
        }
        cantidad = cantidad + 1;
    }

    public Objecto obtenerEnPosicion(int posicion) {
        if (posicion < 0 || posicion >= cantidad) {
            return null;
        }
        Nodo nodoActual = cabeza;
        for (int indice = 0; indice < posicion; indice++) {
            nodoActual = nodoActual.obtenerSiguiente();
        }
        return nodoActual.obtenerDato();
    }

    public boolean eliminarEnPosicion(int posicion) {
        if (posicion < 0 || posicion >= cantidad) {
            return false;
        }
        if (posicion == 0) {
            cabeza = cabeza.obtenerSiguiente();
        } else {
            Nodo nodoAnterior = cabeza;
            for (int indice = 0; indice < posicion - 1; indice++) {
                nodoAnterior = nodoAnterior.obtenerSiguiente();
            }
            Nodo nodoAEliminar = nodoAnterior.obtenerSiguiente();
            nodoAnterior.establecerSiguiente(nodoAEliminar.obtenerSiguiente());
        }
        cantidad = cantidad - 1;
        return true;
    }
}