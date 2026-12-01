public class Pila<T> {
    private static class Nodo<T> { T dato; Nodo<T> siguiente; Nodo(T d, Nodo<T> s) { dato=d; siguiente=s; } }
    private Nodo<T> cima;
    private int cantidad;
    public void apilar(T dato) { cima = new Nodo<>(dato, cima); cantidad++; }
    public T desapilar() {
        if (estaVacia()) throw new IllegalStateException("Pila vacía");
        T dato = cima.dato; cima = cima.siguiente; cantidad--; return dato;
    }
    public boolean estaVacia() { return cantidad == 0; }
    public int tamano() { return cantidad; }
    public Pila<T> copia() {
        Pila<T> auxiliar = new Pila<>(), resultado = new Pila<>();
        for (Nodo<T> n = cima; n != null; n = n.siguiente) auxiliar.apilar(n.dato);
        while (!auxiliar.estaVacia()) resultado.apilar(auxiliar.desapilar());
        return resultado;
    }
}
