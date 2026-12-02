public class Cola<T> {
    private Nodo<T> primero;
    private Nodo<T> ultimo;

    public Cola() {
        primero = null;
        ultimo = null;
    }

    public void encolar(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor, null);
        if (ultimo == null) {
            primero = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
        }
        ultimo = nuevo;
    }

    public T desencolar() {
        assert !estaVacia();
        T valor = primero.getValor();
        primero = primero.getSiguiente();
        if (primero == null) {
            ultimo = null;
        }
        return valor;
    }

    public boolean estaVacia() {
        return primero == null;
    }
}
