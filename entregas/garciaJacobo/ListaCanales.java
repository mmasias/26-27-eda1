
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

    public void mostrar(Console console) {
        NodoCanal actual = cabeza;

        console.writeln("\n========== CANALES DE LA MAQUINA ==========");

        while (actual != null) {
            Canal canal = actual.getCanal();

            console.writeln("\nCodigo: " + canal.getCodigo());
            console.writeln("Producto: " + canal.getNombre());
            console.writeln("Precio: " + canal.getPrecio() + " centimos");
            console.writeln("Unidades disponibles: " + canal.getCantidadUnidades());

            if (canal.estaAgotado()) {
                console.writeln("Estado: AGOTADO");
            } else {
                console.writeln("Estado: DISPONIBLE");
            }

            actual = actual.getSiguiente();
        }

        console.writeln("==========================================");
    }
}
