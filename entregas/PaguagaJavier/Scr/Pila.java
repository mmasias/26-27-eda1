public class Pila {
    private Nodo cima;
    private int cantidad;

    public Pila() {
        this.cima = null;
        this.cantidad = 0;
    }

    public boolean estaVacia() {
        return cantidad == 0;
    }

    public int obtenerCantidad() {
        return cantidad;
    }

    public void apilar(Objecto dato) {
        Nodo nuevoNodo = new Nodo(dato);
        nuevoNodo.establecerSiguiente(cima);
        cima = nuevoNodo;
        cantidad = cantidad + 1;
    }

    public Objecto desapilar() {
        if (estaVacia()) {
            return null;
        }
        Objecto datoExtraido = cima.obtenerDato();
        cima = cima.obtenerSiguiente();
        cantidad = cantidad - 1;
        return datoExtraido;
    }

    public Objecto obtenerCima() {
        if (estaVacia()) {
            return null;
        }
        return cima.obtenerDato();
    }
}