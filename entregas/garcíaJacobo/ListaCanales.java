package entregas.garcíaJacobo;

public class ListaCanales {
    private NodoCanal cabeza;

    public ListaCanales() {
        this.cabeza = null;
    }

    public void insertar(Canal canal) {
        NodoCanal nuevo = new NodoCanal(canal, null);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoCanal auxiliar = cabeza;
            while (auxiliar.getSiguiente() != null) {
                auxiliar = auxiliar.getSiguiente();
            }
            auxiliar.setSiguiente(nuevo);
        }

    }

    public Canal buscar(int codigo) {
        NodoCanal actual = cabeza;
        while (actual != null) {
            if (codigo == actual.getCanal().getCodigo()) {
                return actual.getCanal();
            } else {
                actual = actual.getSiguiente();
            }
        }
        return null;
    }
}
