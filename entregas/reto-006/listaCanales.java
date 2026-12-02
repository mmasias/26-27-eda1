public class listaCanales {
    private nodoCanal primero;
    private nodoCanal ultimo;

    public listaCanales() {
        primero = null;
        ultimo = null;
    }

    public void insertar(canal nuevoCanal) {
        nodoCanal nuevo = new nodoCanal(nuevoCanal, null);

        if (primero == null) {
            primero = nuevo;
        } else {
            ultimo.setSiguiente(nuevo);
        }

        ultimo = nuevo;
    }

    public canal buscar(int codigo) {
        nodoCanal actual = primero;

        while (actual != null) {
            if (actual.getDato().getCodigo() == codigo) {
                return actual.getDato();
            }

            actual = actual.getSiguiente();
        }

        return null;
    }
}