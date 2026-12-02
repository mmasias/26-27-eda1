public class ListaCanales {
    private NodoCanal primero;

    public ListaCanales() {
        primero = null;
    }

    public void añadirCanal(int numeroCanal, int precioCanal) {
        Canal canalCreado = new Canal(precioCanal, numeroCanal);
        NodoCanal nodoCreado = new NodoCanal(canalCreado, primero);
        if(primero != null){
            primero = nodoCreado; 
        }
        
    }

    

}
