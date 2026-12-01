public class ListaCanales {

    private Nodo primero;

    private static class Nodo {
        Canal canal;
        Nodo siguiente;

        Nodo(Canal canal, Nodo siguiente) {
            this.canal = canal;
            this.siguiente = siguiente;
        }
    }

    public ListaCanales() {
        primero = null;
    }

    public boolean agregar(Canal canal) {
        if (canal == null || buscar(canal.getCodigo()) != null) {
            return false;
        }

        primero = new Nodo(canal, primero);
        return true;
    }

    public Canal buscar(String codigo) {
        Nodo actual = primero;

        while (actual != null) {
            if (actual.canal.getCodigo().equals(codigo)) {
                return actual.canal;
            }

            actual = actual.siguiente;
        }

        return null;
    }

    public boolean estaVacia() {
        return primero == null;
    }
}
