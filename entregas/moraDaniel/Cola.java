public class Cola<T> {

    private Nodo<T> primerNodo = null;
    private Nodo<T> ultimoNodo = null;
    private int cantidadElementos = 0;

    public void encolar(T valor) {
        Nodo<T> nodoNuevo = new Nodo<>(valor);
        if (estaVacia()) {
            primerNodo = nodoNuevo;
        } else {
            ultimoNodo.siguiente = nodoNuevo;
        }
        ultimoNodo = nodoNuevo;
        cantidadElementos++;
    }

    public T desencolar() {
        if (estaVacia()) {
            return null;
        }
        T valorSaliente = primerNodo.valor;
        primerNodo = primerNodo.siguiente;
        if (primerNodo == null) {
            ultimoNodo = null;
        }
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
