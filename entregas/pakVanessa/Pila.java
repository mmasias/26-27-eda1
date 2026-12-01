public class Pila<T> {

    private Nodo<T> cima;
    private int cantidad;
    private int capacidad;

    public Pila(int capacidad) {
        this.capacidad = capacidad;
        cima = null;
        cantidad = 0;
    }

    public boolean apilar(T dato) {
        if (estaLlena()) {
            return false;
        }

        Nodo<T> nuevo = new Nodo<T>(dato);
        nuevo.siguiente = cima;
        cima = nuevo;
        cantidad++;

        return true;
    }

    public T desapilar() {
        if (estaVacia()) {
            return null;
        }

        T dato = cima.dato;
        cima = cima.siguiente;
        cantidad--;

        return dato;
    }

    public boolean estaVacia() {
        return cima == null;
    }

    public boolean estaLlena() {
        return cantidad >= capacidad;
    }

    public int getCantidad() {
        return cantidad;
    }
}