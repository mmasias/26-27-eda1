public class Lista<T> {
    private Nodo<T> cabeza;
    private Nodo<T> ultimo;
    private int tamano;

    public Lista() {
        cabeza = null;
        ultimo = null;
        tamano = 0;
    }

    public void insertarAlFinal(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
        }
        ultimo = nuevo;
        tamano++;
    }

    public boolean contiene(T valor) {
        Nodo<T> actual = cabeza;
        while (actual != null && actual.getValor() != valor) {
            actual = actual.getSiguiente();
        }
        return actual != null;
    }

    public boolean eliminar(T valor) {
        Nodo<T> dummy = new Nodo<>(null);
        dummy.setSiguiente(cabeza);

        Nodo<T> anterior = dummy;
        while (anterior.getSiguiente() != null && anterior.getSiguiente().getValor() != valor) {
            anterior = anterior.getSiguiente();
        }
        if (anterior.getSiguiente() == null) {
            return false;
        }

        Nodo<T> eliminado = anterior.getSiguiente();
        anterior.setSiguiente(eliminado.getSiguiente());
        if (eliminado == ultimo) {
            ultimo = (anterior == dummy) ? null : anterior;
        }
        cabeza = dummy.getSiguiente();
        tamano--;
        return true;
    }

    public int tamano() {
        return tamano;
    }

    public boolean estaVacia() {
        return tamano == 0;
    }

    public Recorrido<T> recorrido() {
        return new Recorrido<>(cabeza);
    }
}
