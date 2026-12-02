public class ListaMonedero {
    private NodoTubo primero;

    public ListaMonedero(){
        primero = null;
    }
    public void añadirTubo(int valor) {
        Tubo crearTubo = new Tubo(valor);
        NodoTubo nuevoNodo = new NodoTubo(crearTubo, null);
        if(primero == null){
            primero = nuevoNodo;
        }else{
            NodoTubo nodoTemporal = primero;
            while (nodoTemporal.getSiguiente() != null) { 
                nodoTemporal = nodoTemporal.getSiguiente();
            }
            nodoTemporal.setSiguiente(nuevoNodo);

        }


    }
    
}
