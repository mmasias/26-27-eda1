public class Pila {
    private Nodo cima;
    private int cantidad;

    public void apilar(int valor) {
        Nodo nuevo = new Nodo(valor);
        nuevo.siguiente = cima;
        cima = nuevo;
        cantidad++;
    }

    public int desapilar() {
        if (estaVacia()) {
            throw new IllegalStateException("Pila vacia");
        }

        int valor = cima.valor;
        cima = cima.siguiente;
        cantidad--;
        return valor;
    }

    public boolean estaVacia() {
        return cima == null;
    }

    public int getCantidad() {
        return cantidad;
    }
}