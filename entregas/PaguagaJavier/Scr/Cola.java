public class Cola {
    private Nodo frente;
    private Nodo finalCola;
    private int cantidad;

    public Cola() {
        this.frente = null;
        this.finalCola = null;
        this.cantidad = 0;
    }

    public boolean estaVacia() {
        return cantidad == 0;
    }

    public int obtenerCantidad() {
        return cantidad;
    }

    public void encolar(Objecto dato) {
        Nodo nuevoNodo = new Nodo(dato);
        if (estaVacia()) {
            frente = nuevoNodo;
            finalCola = nuevoNodo;
        } else {
            finalCola.establecerSiguiente(nuevoNodo);
            finalCola = nuevoNodo;
        }
        cantidad = cantidad + 1;
    }

    public Objecto desencolar() {
        if (estaVacia()) {
            return null;
        }
        Objecto datoExtraido = frente.obtenerDato();
        frente = frente.obtenerSiguiente();
        if (frente == null) {
            finalCola = null;
        }
        cantidad = cantidad - 1;
        return datoExtraido;
    }

    public Objecto obtenerFrente() {
        if (estaVacia()) {
            return null;
        }
        return frente.obtenerDato();
    }
}