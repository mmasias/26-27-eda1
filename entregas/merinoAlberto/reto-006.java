static class Nodo {
    String dato;
    Nodo siguiente;

    public Nodo(String dato) {
        this.dato = dato;
        siguiente = null;
    }
}

static class Cola {
    private Nodo primero;
    private Nodo ultimo;

    public Cola() {
        primero = null;
        ultimo = null;
    }

    public void encolar(String producto) {
        Nodo nuevo = new Nodo(producto);

        if (primero == null) {
            primero = nuevo;
        } else {
            ultimo.siguiente = nuevo;
        }

        ultimo = nuevo;
    }

    public String desencolar() {
        if (primero == null) {
            return null;
        }

        String producto = primero.dato;
        primero = primero.siguiente;

        if (primero == null) {
            ultimo = null;
        }

        return producto;
    }

    public boolean estaVacia() {
        return primero == null;
    }
}