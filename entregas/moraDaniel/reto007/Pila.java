public class Pila<T> {

    private Nodo<T> cima = null;
    private int cantidadElementos = 0;

    public void apilar(T elemento) {
        Nodo<T> nodoNuevo = new Nodo<>(elemento);
        nodoNuevo.siguiente = cima;
        cima = nodoNuevo;
        cantidadElementos++;
    }

    public T desapilar() {
        assert !estaVacia() : "desapilar de una pila vacía";
        T elementoSaliente = cima.elemento;
        cima = cima.siguiente;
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
