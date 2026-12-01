
public class ListaCanales {

    private NodoCanal primero;
    private int tamaño;

    public ListaCanales() {
        primero = null;
        tamaño = 0;
    }

    public boolean estaVacia() {
        return primero == null;
    }

    public void insertar(Canal canal) {
        if (buscar(canal.getCodigo()) != null) {
            System.out.println("El código ya existe.");
            return;
        }

        NodoCanal nuevo = new NodoCanal(canal);

        if (estaVacia()) {
            primero = nuevo;
        } else {
            NodoCanal actual = primero;

            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }

            actual.setSiguiente(nuevo);
        }

        tamaño++;
    }

    public Canal buscar(int codigo) {
        NodoCanal actual = primero;

        while (actual != null) {
            if (actual.getCanal().getCodigo() == codigo) {
                return actual.getCanal();
            }

            actual = actual.getSiguiente();
        }

        return null;
    }

    public int getTamaño() {
        return tamaño;
    }

    public void mostrar() {
        NodoCanal actual = primero;

        if (estaVacia()) {
            System.out.println("No hay canales disponibles.");
            return;
        }

        while (actual != null) {
            actual.getCanal().mostrarInformacion();
            System.out.println("----------------------");

            actual = actual.getSiguiente();
        }
    }
}
