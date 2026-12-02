public class Pila<T> {
    private Nodo<T> cima;
    private int tamaño;

    public Pila() {
        cima = null;
        tamaño = 0;
    }

    public void apilar(T valor) {
        cima = new Nodo<>(valor, cima);
        tamaño++;
    }

    public T desapilar() {
        assert !estaVacia();
        T valor = cima.getValor();
        cima = cima.getSiguiente();
        tamaño--;
        return valor;
    }

    public boolean estaVacia() {
        return cima == null;
    }

    public int tamaño() {
        return tamaño;
    }
}
