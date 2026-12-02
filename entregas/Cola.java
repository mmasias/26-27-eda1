package entregas;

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
        Nodo<T> nuevo = new Nodo<>(valor, null);
        if (ultimo == null) {
            primero = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
        }
        ultimo = nuevo;
        tamano++;
    }

    public T desencolar() {
        assert !estaVacia();
        T valor = primero.getValor();
        primero = primero.getSiguiente();
        if (primero == null) {
            ultimo = null;
        }
        tamano--;
        return valor;
    }

    public int tamano() {
        return tamano;
    }

    public boolean estaVacia() {
        return primero == null;
    }
}