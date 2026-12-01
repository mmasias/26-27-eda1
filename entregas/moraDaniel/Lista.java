public class Lista<T> {

    private Nodo<T> primerNodo = null;
    private int cantidadElementos = 0;

    public void insertarAlFinal(T valor) {
        Nodo<T> nodoNuevo = new Nodo<>(valor);
        if (primerNodo == null) {
            primerNodo = nodoNuevo;
        } else {
            Nodo<T> nodoActual = primerNodo;
            while (nodoActual.siguiente != null) {
                nodoActual = nodoActual.siguiente;
            }
            nodoActual.siguiente = nodoNuevo;
        }
        cantidadElementos++;
    }

    public T obtenerEnPosicion(int posicion) {
        if (posicion < 0 || posicion >= cantidadElementos) {
            return null;
        }
        Nodo<T> nodoActual = primerNodo;
        for (int pasoDado = 0; pasoDado < posicion; pasoDado++) {
            nodoActual = nodoActual.siguiente;
        }
        return nodoActual.valor;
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
