public class Pila<T> {
    private Nodo<T> cima;

    public Pila() {
        cima = null;
    }

    public void apilar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        nuevo.siguiente = cima;
        cima = nuevo;
    }

    public T desapilar() {
        if (estaVacia()) {
            return null;
        }

        T dato = cima.dato;
        cima = cima.siguiente;

        return dato;
    }

    public T consultarCima() {
        return estaVacia() ? null : cima.dato;
    }

    public boolean estaVacia() {
        return cima == null;
    }

    public int cantidad() {
        int total = 0;
        Nodo<T> actual = cima;

        while (actual != null) {
            total++;
            actual = actual.siguiente;
        }

        return total;
    }
}