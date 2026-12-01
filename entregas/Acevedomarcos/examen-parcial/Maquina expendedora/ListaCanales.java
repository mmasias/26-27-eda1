public class ListaCanales {
    private NodoCanal primero;

    public void insertar(Canal canal) {
        if (buscar(canal.getCodigo()) != null) {
            return;
        }

        NodoCanal nuevo = new NodoCanal(canal);
        nuevo.siguiente = primero;
        primero = nuevo;
    }

    public Canal buscar(int codigo) {
        NodoCanal actual = primero;

        while (actual != null) {
            if (actual.canal.getCodigo() == codigo) {
                return actual.canal;
            }

            actual = actual.siguiente;
        }

        return null;
    }
}