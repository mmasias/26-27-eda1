public class ListaCanales {
    private NodoCanal cabeza;

    public ListaCanales() {
        cabeza = null;
    }

    public boolean insertar(Canal canal) {
        if (buscar(canal.getCodigo()) != null) {
            return false;
        }

        NodoCanal nuevo = new NodoCanal(canal);

        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoCanal auxiliar = cabeza;

            while (auxiliar.siguiente != null) {
                auxiliar = auxiliar.siguiente;
            }

            auxiliar.siguiente = nuevo;
        }

        return true;
    }

    public Canal buscar(int codigo) {
        NodoCanal auxiliar = cabeza;

        while (auxiliar != null) {
            if (auxiliar.canal.getCodigo() == codigo) {
                return auxiliar.canal;
            }

            auxiliar = auxiliar.siguiente;
        }

        return null;
    }

    public void mostrar() {
        NodoCanal auxiliar = cabeza;

        while (auxiliar != null) {
            Canal canal = auxiliar.canal;

            System.out.println(
                "Codigo: " + canal.getCodigo()
                + " | Producto: " + canal.getProducto()
                + " | Precio: "
                + MaquinaExpendedora.formatoDinero(canal.getPrecio())
                + " | Unidades: " + canal.getUnidades()
            );

            auxiliar = auxiliar.siguiente;
        }
    }
}