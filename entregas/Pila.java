package entregas;

public class Pila<T> {
    private Nodo<T> cima;
    private int tamano;

    public Pila() {
        cima = null;
        tamano = 0;
    }

    public void apilar(T valor) {
        cima = new Nodo<>(valor, cima);
        tamano++;
    }

    public T desapilar() {
        assert !estaVacia();
        T valor = cima.getValor();
        cima = cima.getSiguiente();
        tamano--;
        return valor;
    }

    public int tamano() {
        return tamano;
    }

    public boolean estaVacia() {
        return cima == null;
    }
}