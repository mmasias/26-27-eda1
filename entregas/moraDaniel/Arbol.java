public class Arbol {

    private static final int SIN_CANAL = -1;

    private final NodoMenu raiz = new NodoMenu("MENÚ", SIN_CANAL);

    public void agregarCategoria(String nombreCategoria) {
        agregarHijo(raiz, new NodoMenu(nombreCategoria, SIN_CANAL));
    }

    public boolean agregarProducto(String nombreCategoria, Canal canal) {
        NodoMenu nodoCategoria = buscarCategoria(nombreCategoria);
        if (nodoCategoria == null) {
            return false;
        }
        agregarHijo(nodoCategoria, new NodoMenu(canal.getNombreProducto(), canal.getCodigo()));
        return true;
    }

    private NodoMenu buscarCategoria(String nombreCategoria) {
        NodoMenu nodoActual = raiz.primerHijo;
        while (nodoActual != null) {
            if (nodoActual.textoPantalla.equals(nombreCategoria)) {
                return nodoActual;
            }
            nodoActual = nodoActual.siguienteHermano;
        }
        return null;
    }

    private void agregarHijo(NodoMenu nodoPadre, NodoMenu nodoHijo) {
        if (nodoPadre.primerHijo == null) {
            nodoPadre.primerHijo = nodoHijo;
            return;
        }
        NodoMenu nodoActual = nodoPadre.primerHijo;
        while (nodoActual.siguienteHermano != null) {
            nodoActual = nodoActual.siguienteHermano;
        }
        nodoActual.siguienteHermano = nodoHijo;
    }

    public String mostrarMenu() {
        String textoMenu = "";
        Pila<NodoMenu> nodosPendientes = new Pila<>();
        Pila<Integer> profundidadesPendientes = new Pila<>();
        nodosPendientes.apilar(raiz);
        profundidadesPendientes.apilar(0);
        while (!nodosPendientes.estaVacia()) {
            NodoMenu nodoActual = nodosPendientes.desapilar();
            int profundidadActual = profundidadesPendientes.desapilar();
            textoMenu = textoMenu + crearSangria(profundidadActual) + nodoActual + "\n";
            if (nodoActual != raiz && nodoActual.siguienteHermano != null) {
                nodosPendientes.apilar(nodoActual.siguienteHermano);
                profundidadesPendientes.apilar(profundidadActual);
            }
            if (nodoActual.primerHijo != null) {
                nodosPendientes.apilar(nodoActual.primerHijo);
                profundidadesPendientes.apilar(profundidadActual + 1);
            }
        }
        return textoMenu;
    }

    private String crearSangria(int profundidad) {
        String espacios = "";
        for (int nivel = 0; nivel < profundidad; nivel++) {
            espacios = espacios + "  ";
        }
        return espacios;
    }

    private static class NodoMenu {

        private final String textoPantalla;
        private final int codigoCanal;
        private NodoMenu primerHijo;
        private NodoMenu siguienteHermano;

        NodoMenu(String textoPantalla, int codigoCanal) {
            this.textoPantalla = textoPantalla;
            this.codigoCanal = codigoCanal;
        }

        @Override
        public String toString() {
            if (codigoCanal == SIN_CANAL) {
                return textoPantalla;
            }
            return "[" + codigoCanal + "] " + textoPantalla;
        }
    }
}
