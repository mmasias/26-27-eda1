public class Lista<T> {

    private Nodo<T> cabeza = null;
    private Nodo<T> ultimo = null;
    private int cantidadElementos = 0;

    public void insertar(T elemento) {
        Nodo<T> nodoNuevo = new Nodo<>(elemento);
        if (estaVacia()) {
            cabeza = nodoNuevo;
        } else {
            ultimo.siguiente = nodoNuevo;
        }
        ultimo = nodoNuevo;
        cantidadElementos++;
    }

    public T getElemento(int posicion) {
        assert posicion >= 0 && posicion < cantidadElementos : "posición fuera de la lista: " + posicion;
        Nodo<T> actual = cabeza;
        for (int paso = 0; paso < posicion; paso++) {
            actual = actual.siguiente;
        }
        return actual.elemento;
    }

    public boolean contiene(T elemento) {
        Nodo<T> actual = cabeza;
        while (actual != null) {
            if (actual.elemento == elemento) {
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }

    public boolean eliminar(T elemento) {
        Nodo<T> dummy = new Nodo<>(null);
        dummy.siguiente = cabeza;
        Nodo<T> anterior = dummy;
        while (anterior.siguiente != null && anterior.siguiente.elemento != elemento) {
            anterior = anterior.siguiente;
        }
        if (anterior.siguiente == null) {
            return false;
        }
        if (anterior.siguiente == ultimo) {
            ultimo = anterior == dummy ? null : anterior;
        }
        anterior.siguiente = anterior.siguiente.siguiente;
        cabeza = dummy.siguiente;
        cantidadElementos--;
        return true;
    }

    public boolean estaVacia() {
        return cantidadElementos == 0;
    }

    public int contarElementos() {
        return cantidadElementos;
    }

    private static class Nodo<T> {

        private T elemento;
        private Nodo<T> siguiente;

        Nodo(T elemento) {
            this.elemento = elemento;
        }
    }
}
