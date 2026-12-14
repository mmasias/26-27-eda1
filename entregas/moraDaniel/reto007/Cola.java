public class Cola<T> {

    private Nodo<T> primero = null;
    private Nodo<T> ultimo = null;
    private int cantidadElementos = 0;

    public void encolar(T elemento) {
        Nodo<T> nodoNuevo = new Nodo<>(elemento);
        if (estaVacia()) {
            primero = nodoNuevo;
        } else {
            ultimo.siguiente = nodoNuevo;
        }
        ultimo = nodoNuevo;
        cantidadElementos++;
    }

    public T desencolar() {
        assert !estaVacia() : "desencolar de una cola vacía";
        T elementoSaliente = primero.elemento;
        primero = primero.siguiente;
        if (primero == null) {
            ultimo = null;
        }
        cantidadElementos--;
        return elementoSaliente;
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
