public class Pila<T> {

    private Nodo<T> nodoCima = null;
    private int cantidadElementos = 0;

    public void apilar(T valor) {
        Nodo<T> nodoNuevo = new Nodo<>(valor);
        nodoNuevo.siguiente = nodoCima;
        nodoCima = nodoNuevo;
        cantidadElementos++;
    }

    public T desapilar() {
        if (estaVacia()) {
            return null;
        }
        T valorSaliente = nodoCima.valor;
        nodoCima = nodoCima.siguiente;
        cantidadElementos--;
        return valorSaliente;
    }

    public boolean estaVacia() {
        return cantidadElementos == 0;
    }

    public int contarElementos() {
        return cantidadElementos;
    }

    private static class Nodo<T> {

        private T valor;
        private Nodo<T> siguiente;

        Nodo(T valor) {
            this.valor = valor;
        }
    }
}