package entregas.BolivarMarcos.Reto006;

class Cola {

    private Producto primero;
    private Producto ultimo;
    private int tamano;

    public Cola() {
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

    public void encolar(Producto producto) {
        if (producto == null) return;

        if (estaVacia()) {
            primero = producto;
        } else {
            ultimo.setSiguiente(producto);
        }
        ultimo = producto;
        tamano++;
    }

    public Producto desencolar() {
        if (estaVacia()) {
            return null;
        }

        Producto vendido = primero;
        primero = primero.getSiguiente();
        vendido.setSiguiente(null);

        if (primero == null) {
            ultimo = null;
        }

        tamano--;
        return vendido;
    }
}
