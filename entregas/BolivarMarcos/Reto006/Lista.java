package entregas.BolivarMarcos.Reto006;

class Lista {

    private Canal primero;
    private Canal ultimo;
    private int tamano;

    public Lista() {
        this.primero = null;
        this.ultimo = null;
        this.tamano = 0;
    }

    public boolean estaVacia() {
        return primero == null;
    }

    public int getTamano() {
        return tamano;
    }

    public void agregar(Canal canal) {
        if (canal == null) return;

        if (estaVacia()) {
            primero = canal;
        } else {
            ultimo.setSiguiente(canal);
        }
        ultimo = canal;
        tamano++;
    }

    public Canal buscar(int codigo) {
        Canal actual = primero;
        while (actual != null) {
            if (actual.getCodigo() == codigo) {
                return actual;
            }
            actual = actual.getSiguiente();
        }
        return null;
    }
}
