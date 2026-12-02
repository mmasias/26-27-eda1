public class Pila<E> {
    private Nodo<E> cima;
    private int cantidad;

    public void apilar(E valor) {
        cima = new Nodo<>(valor, cima);
        cantidad++;
    }

    public E desapilar() {
        assert !estaVacia();
        E valor = cima.valor;
        cima = cima.siguiente;
        cantidad--;
        return valor;
    }

    public boolean estaVacia() {
        return cima == null;
    }

    public int cantidad() {
        return cantidad;
    }

    public int contar(E valorBuscado) {
        int coincidencias = 0;
        for (Nodo<E> actual = cima; actual != null; actual = actual.siguiente) {
            if (actual.valor.equals(valorBuscado)) {
                coincidencias++;
            }
        }
        return coincidencias;
    }
}
