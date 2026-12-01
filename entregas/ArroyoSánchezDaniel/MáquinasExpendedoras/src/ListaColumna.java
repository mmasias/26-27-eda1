public class ListaColumna {
    private NodoColumna primero;
    private NodoColumna ultimo;

    public void agregarFila(ListaFilas listaFilas) {
        NodoColumna nuevoNodo = new NodoColumna(listaFilas);
        if (primero == null) {
            primero = nuevoNodo;
            ultimo = nuevoNodo;
        } else {
            ultimo.siguiente = nuevoNodo;
            ultimo = nuevoNodo;
        }
    }

    public HuecoProducto buscarCandidato(int codigo) {
        NodoColumna actual = primero;
        while (actual != null) {
            HuecoProducto candidato = actual.listaFilas.buscarProducto(codigo);
            if (candidato != null) {
                return candidato;
            }
            actual = actual.siguiente;
        }
        return null;
    }
}