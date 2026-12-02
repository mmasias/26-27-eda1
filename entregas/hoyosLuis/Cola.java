public class Cola<T> {
    private Nodo<T> primero;
    private Nodo<T> ultimo;
    private int tamaño;

    public Cola() {
        primero = null;
        ultimo = null;
        tamaño = 0;
    }

    public void encolar(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor, null);
        if (ultimo == null) {
            primero = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
        }
        ultimo = nuevo;
        tamaño++;
    }

    public T desencolar() {
        assert !estaVacia();
        T valor = primero.getValor();
        primero = primero.getSiguiente();
        if (primero == null) {
            ultimo = null;
        }
        tamaño--;
        return valor;
    }

    public boolean estaVacia() {
        return primero == null;
    }

    public int tamaño() {
        return tamaño;
    }
}
