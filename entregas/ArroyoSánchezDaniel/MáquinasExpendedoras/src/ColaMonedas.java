public class ColaMonedas {
    private NodoMonedas siguiente;
    private NodoMonedas ultima;
    private int tamaño;
    private int capacidad;

    public ColaMonedas(int capacidad) {
        this.capacidad = capacidad;
        this.siguiente = null;
        this.ultima = null;
        this.tamaño = 0;
    }

    public boolean estaVacia() {
        return tamaño == 0;
    }

    public boolean estaLleno() {
        return tamaño == capacidad;
    }

    public int getTamaño() {
        return tamaño;
    }

    public void encolar(int valor) {
        if (tamaño < capacidad) {
            NodoMonedas nuevoNodo = new NodoMonedas(valor);
            if (estaVacia()) {
                siguiente = nuevoNodo;
                ultima = nuevoNodo;
            } else {
                ultima.siguiente = nuevoNodo;
                ultima = nuevoNodo;
            }
            tamaño++;
        } else {

        }
    }

    public int desencolar() {
        if (estaVacia()) {
            return -1;
        } else {
            int valor = siguiente.valorCentimos;
            siguiente = siguiente.siguiente;
            if (siguiente == null) {
                ultima = null;
            }
            tamaño--;
            return valor;

        }
    }

}
