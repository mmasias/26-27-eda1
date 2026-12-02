
public class Pila {
    private Nodo cima;
    private int cantidad;
    private int capacidad;

    public Pila(int capacidad) {
        cima = null;
        cantidad = 0;
        this.capacidad = capacidad;
    }

    public boolean apilar(int dato) {
        if (estaLlena()) {
            return false;
        }

        Nodo nuevo = new Nodo(dato);
        nuevo.siguiente = cima;
        cima = nuevo;
        cantidad++;

        return true;
    }

    public int desapilar() {
        if (estaVacia()) {
            return -1;
        }

        int dato = cima.dato;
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

    public int getCapacidad() {
        return capacidad;
    }
}
