package entregas.uretaAaron;

public class Pila {
    private Nodo cima;
    private int cantidad;
    private final int capacidad;

    public Pila(int capacidad) {
        assert capacidad > 0 : "Error: La capacidad debe ser positiva";
        this.capacidad = capacidad;
        this.cima = null;
        this.cantidad = 0;
    }

    public void apilar(Object dato) {
        assert !estaLlena() : "Error: Pila llena";
        Nodo nuevo = new Nodo(dato);
        nuevo.setSiguiente(cima);
        cima = nuevo;
        cantidad++;
    }

    public Object desapilar() {
        assert !estaVacia() : "Error: Pila vacia";
        Object dato = cima.getDato();
        cima = cima.getSiguiente();
        cantidad--;
        return dato;
    }

    public boolean estaVacia() {
        return cima == null;
    }

    public boolean estaLlena() {
        return cantidad >= capacidad;
    }

    public int getCantidad() {
        return cantidad;
    }
}