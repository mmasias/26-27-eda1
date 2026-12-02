final class Nodo<E> {
    final E valor;
    Nodo<E> siguiente;

    Nodo(E valor, Nodo<E> siguiente) {
        this.valor = valor;
        this.siguiente = siguiente;
    }
}
