public class ListaCanales {
    private NodoCanal primero;

    public ListaCanales() {
        primero = null;
    }

    public void añadirCanal(int numeroCanal, int precioCanal) {
        Canal canalCreado = new Canal(precioCanal, numeroCanal);
        NodoCanal nodoCreado = new NodoCanal(canalCreado, primero);
       primero = nodoCreado;
        
    }

    public Canal buscarCanal(int numeroCanal){
        NodoCanal temporal = primero;

        while (temporal != null && temporal.getCanal().obtenerNumeroCanal() != numeroCanal) {
            temporal = temporal.getSiguiente();
        }

        return temporal.getCanal();
    }

}
