
public class Cola {

    private Nodo primero;
    private Nodo ultimo;
    private int tamaño;

    public Cola() {
        primero = null;
        ultimo = null;
        tamaño = 0;
    }

    public boolean estaVacia() {
        return primero == null;
    }

    public void encolar(int dato) {
        Nodo nuevo = new Nodo(dato);

        if (estaVacia()) {
            primero = nuevo;
            ultimo = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
            ultimo = nuevo;
        }

        tamaño++;
    }

    public int desencolar() {
        if (estaVacia()) {
            return -1;
        }

        int dato = primero.getDato();
        primero = primero.getSiguiente();

        if (primero == null) {
            ultimo = null;
        }

        tamaño--;
        return dato;
    }

    public int primero() {
        if (estaVacia()) {
            return -1;
        }

        return primero.getDato();
    }

    public int getTamaño() {
        return tamaño;
    }

    public void vaciar() {
        primero = null;
        ultimo = null;
        tamaño = 0;
    }

    public void mostrar() {
        Nodo actual = primero;

        while (actual != null) {
            System.out.print(actual.getDato() + " ");
            actual = actual.getSiguiente();
        }

        System.out.println();
    }
}
