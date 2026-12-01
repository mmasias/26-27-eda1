package entregas.garrastazuAsier;

public class Pila {

    private Object[] elementos;
    private int cima;

    public Pila(int capacidad) {
        elementos = new Object[capacidad];
        cima = 0;
    }

    public void apilar(Object elemento) {
        if (cima < elementos.length) {
            elementos[cima] = elemento;
            cima++;
        } else {
            System.out.println("La pila esta llena.");
        }
    }

    public Object desapilar() {
        if (!estaVacia()) {
            cima--;

            Object elemento = elementos[cima];
            elementos[cima] = null;

            return elemento;
        }

        return null;
    }

    public boolean estaVacia() {
        return cima == 0;
    }

    public int getCantidad() {
        return cima;
    }

    public boolean estaLlena() {
        return cima == elementos.length;
    }
}
