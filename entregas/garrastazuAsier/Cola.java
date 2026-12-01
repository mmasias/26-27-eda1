package entregas.garrastazuAsier;
public class Cola {

    private Object[] elementos;
    private int primero;
    private int ultimo;
    private int cantidad;

    public Cola(int capacidad) {
        elementos = new Object[capacidad];
        primero = 0;
        ultimo = 0;
        cantidad = 0;
    }

    public void encolar(Object elemento) {
        if (cantidad < elementos.length) {
            elementos[ultimo] = elemento;
            ultimo = (ultimo + 1) % elementos.length;
            cantidad++;
        } else {
            System.out.println("La cola esta llena.");
        }
    }

    public Object desencolar() {
        if (!estaVacia()) {
            Object elemento = elementos[primero];

            elementos[primero] = null;
            primero = (primero + 1) % elementos.length;
            cantidad--;

            return elemento;
        }

        return null;
    }

    public boolean estaVacia() {
        return cantidad == 0;
    }

    public boolean estaLlena() {
        return cantidad == elementos.length;
    }

    public int getCantidad() {
        return cantidad;
    }
}
