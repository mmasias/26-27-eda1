public class cola {
    private nodo primero;
    private nodo ultimo;

    public cola() {
        primero = null;
        ultimo = null;
    }

    public void encolar(int valor) {
        nodo nuevo = new nodo(valor, null);

        if (ultimo == null) {
            primero = nuevo;
        } else {
            ultimo.setsiguiente(nuevo);
        }

        ultimo = nuevo;
    }

    public int desencolar() {
        assert !esta_vacia();

        int valor = primero.getvalor();
        primero = primero.getsiguiente();

        if (primero == null) {
            ultimo = null;
        }

        return valor;
    }

    public boolean esta_vacia() {
        return primero == null;
    }
}