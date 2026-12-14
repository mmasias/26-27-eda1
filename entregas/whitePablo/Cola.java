public class Cola<T> {
    private Nodo<T> primero;
    private Nodo<T> ultimo;
    private int tamano;

    public Cola() {
        primero = null;
        ultimo = null;
        tamano = 0;
    }

    public void encolar(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        if (ultimo == null) {
            primero = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
        }
        ultimo = nuevo;
        tamano++;
    }

    public T desencolar() {
        assert !estaVacia() : "No se puede desencolar de una cola vacía";
        T valor = primero.getValor();
        primero = primero.getSiguiente();
        if (primero == null) {
            ultimo = null;
        }
        tamano--;
        return valor;
    }

    public boolean estaVacia() {
        return primero == null;
    }

    public int tamano() {
        return tamano;
    }
}
