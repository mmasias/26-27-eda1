public class Recorrido<T> {
    private Nodo<T> actual;

    Recorrido(Nodo<T> primero) {
        actual = primero;
    }

    public boolean haySiguiente() {
        return actual != null;
    }

    public T siguiente() {
        assert haySiguiente() : "El recorrido ya ha terminado";
        T valor = actual.getValor();
        actual = actual.getSiguiente();
        return valor;
    }
}
