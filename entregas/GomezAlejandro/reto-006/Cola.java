
public class Cola {
    private Nodo primero;
    private Nodo ultimo;
    private int cantidad;

    public Cola() {
        primero = null;
        ultimo = null;
        cantidad = 0;
    }

    public void encolar(int dato) {
        Nodo nuevo = new Nodo(dato);

        if (primero == null) {
            primero = nuevo;
        } else {
            ultimo.siguiente = nuevo;
        }

        ultimo = nuevo;
        cantidad++;
    }

    public int desencolar() {
        if (estaVacia()) {
            return -1;
        }

        int dato = primero.dato;
        primero = primero.siguiente;
        cantidad--;

        if (primero == null) {
            ultimo = null;
        }

        return dato;
    }

    public boolean estaVacia() {
        return primero == null;
    }

    public int getCantidad() {
        return cantidad;
    }
}
