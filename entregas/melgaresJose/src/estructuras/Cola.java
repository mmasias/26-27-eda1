package estructuras;

public class Cola {
    private Nodo primero;
    private Nodo ultimo;

    public Cola() {
        primero = null;
        ultimo = null;
    }

    public void encolar(String valor) {
        Nodo nuevo = new Nodo(valor, null);
        if (ultimo == null) {
            primero = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
        }
        ultimo = nuevo;
    }

    public String desencolar() {
        assert !estaVacia();
        String valor = primero.getValor();
        primero = primero.getSiguiente();
        if (primero == null) {
            ultimo = null;
        }
        return valor;
    }

    public boolean estaVacia() {
        return primero == null;
    }
}