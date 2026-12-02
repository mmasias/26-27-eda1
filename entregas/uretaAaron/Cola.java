package entregas.uretaAaron;

public class Cola {
    private Nodo primero;
    private Nodo ultimo;
    private int cantidad;

    public Cola() {
        this.primero = null;
        this.ultimo = null;
        this.cantidad = 0;
    }

    public void encolar(Object dato) {
        Nodo nuevo = new Nodo(dato);
        if (estaVacia()) {
            primero = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
        }
        ultimo = nuevo;
        cantidad++;
    }

    public Object desencolar() {
        assert !estaVacia() : "Error: Cola vacia";
        Object dato = primero.getDato();
        primero = primero.getSiguiente();
        if (primero == null) {
            ultimo = null;
        }
        cantidad--;
        return dato;
    }

    public boolean estaVacia() {
        return primero == null;
    }

    public int getCantidad() {
        return cantidad;
    }
}