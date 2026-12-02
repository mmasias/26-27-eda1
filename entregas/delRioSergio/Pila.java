public class Pila<T> {
    private Nodo<T> cima;

    public Pila() {
        cima = null;
    }

    public void apilar(T valor) {
        cima = new Nodo<>(valor, cima);
    }

    public T desapilar() {
        assert !estaVacia();
        T valor = cima.getValor();
        cima = cima.getSiguiente();
        return valor;
    }

    public boolean estaVacia() {
        return cima == null;
    }
}
