public class ListaCanales {
    private class Nodo {
        Canal canal;
        Nodo siguiente;

        Nodo(Canal canal) {
            this.canal = canal;
            this.siguiente = null;
        }
    }

    private Nodo primero;

    public ListaCanales() {
        this.primero = null;
    }

    public void agregar(Canal canal) {
        Nodo nuevo = new Nodo(canal);
        if (this.primero == null) {
            this.primero = nuevo;
            return;
        }
        Nodo actual = this.primero;
        while (actual.siguiente != null) {
            actual = actual.siguiente;
        }
        actual.siguiente = nuevo;
    }

    public Canal buscarPorCodigo(int codigo) {
        Nodo actual = this.primero;
        while (actual != null) {
            if (actual.canal.getCodigo() == codigo) {
                return actual.canal;
            }
            actual = actual.siguiente;
        }
        return null;
    }
}