public class Cola<T> {
    private final Lista<T> elementos = new Lista<>();
    public void encolar(T dato) { elementos.agregar(dato); }
    public T desencolar() { return elementos.retirarPrimero(); }
    public boolean estaVacia() { return elementos.tamano() == 0; }
    public int tamano() { return elementos.tamano(); }
}
