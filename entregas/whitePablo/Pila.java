public class Pila<T> {
    private Nodo<T> cima;
    private int tamano;

    public Pila() {
        cima = null;
        tamano = 0;
    }

    public void apilar(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        nuevo.setSiguiente(cima);
        cima = nuevo;
        tamano++;
    }

    public T desapilar() {
        assert !estaVacia() : "No se puede desapilar de una pila vacía";
        T valor = cima.getValor();
        cima = cima.getSiguiente();
        tamano--;
        return valor;
    }

    public boolean estaVacia() {
        return cima == null;
    }

    public int tamano() {
        return tamano;
    }
}
