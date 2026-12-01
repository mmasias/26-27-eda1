public class ListaFilas {
    private NodoFilas primero;
    private NodoFilas ultimo;

    public void agregarHueco(HuecoProducto hueco) {
        NodoFilas nuevoNodo = new NodoFilas(hueco);
        if (primero == null) {
            primero = nuevoNodo;
            ultimo = nuevoNodo;
        } else {
            ultimo.siguiente = nuevoNodo;
            ultimo = nuevoNodo;
        }
    }

    public HuecoProducto buscarProducto(int codigo) {
        NodoFilas actual = primero;
        while (actual != null) {
            if (actual.hueco.getCodigo() == codigo) {
                return actual.hueco;
            }
            actual = actual.siguiente;
        }
        return null;
    }

}