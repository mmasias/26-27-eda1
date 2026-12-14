public class Recorridos {

    private Carrera carrera;

    public Recorridos(Carrera carrera) {
        this.carrera = carrera;
    }

    public boolean hayCamino(String desde, String hasta) {
        return buscarRuta(desde, hasta) != null;
    }

    public NodoAsignatura[] buscarRuta(String desde, String hasta) {
        NodoAsignatura inicio = carrera.buscar(desde);
        NodoAsignatura destino = carrera.buscar(hasta);
        if (inicio == null || destino == null) {
            return null;
        }

        int total = carrera.getNumAsignaturas();
        boolean[] visitado = new boolean[total];
        NodoAsignatura[] predecesor = new NodoAsignatura[total];
        NodoAsignatura[] pila = new NodoAsignatura[total];
        int cima = 0;

        pila[cima] = inicio;
        cima++;
        visitado[carrera.indiceDe(inicio)] = true;

        while (cima > 0) {
            cima--;
            NodoAsignatura actual = pila[cima];

            if (actual == destino) {
                return reconstruirRuta(inicio, destino, predecesor);
            }

            for (int i = 0; i < actual.getNumSiguientes(); i++) {
                NodoAsignatura vecino = actual.getSiguiente(i);
                int indiceVecino = carrera.indiceDe(vecino);
                if (!visitado[indiceVecino]) {
                    visitado[indiceVecino] = true;
                    predecesor[indiceVecino] = actual;
                    pila[cima] = vecino;
                    cima++;
                }
            }
        }
        return null;
    }

    private NodoAsignatura[] reconstruirRuta(NodoAsignatura inicio, NodoAsignatura destino, NodoAsignatura[] predecesor) {
        NodoAsignatura[] alReves = new NodoAsignatura[carrera.getNumAsignaturas()];
        int longitud = 0;
        NodoAsignatura paso = destino;
        while (paso != null) {
            alReves[longitud] = paso;
            longitud++;
            paso = paso == inicio ? null : predecesor[carrera.indiceDe(paso)];
        }
        NodoAsignatura[] ruta = new NodoAsignatura[longitud];
        for (int i = 0; i < longitud; i++) {
            ruta[i] = alReves[longitud - 1 - i];
        }
        return ruta;
    }

    public void imprimirRuta(String desde, String hasta) {
        if (carrera.buscarOAvisar(desde) == null || carrera.buscarOAvisar(hasta) == null) {
            return;
        }
        NodoAsignatura[] ruta = buscarRuta(desde, hasta);
        if (ruta == null) {
            System.out.println("No hay ruta de " + desde + " a " + hasta);
            return;
        }
        String texto = "Ruta " + desde + " → " + hasta + ":";
        for (int i = 0; i < ruta.length; i++) {
            texto = texto + (i == 0 ? " " : " → ") + ruta[i].getEtiqueta() + "(s" + ruta[i].getSemestre() + ")";
        }
        System.out.println(texto);
    }

    public boolean[] alcanzables(NodoAsignatura origen, boolean haciaAtras) {
        int total = carrera.getNumAsignaturas();
        boolean[] visitado = new boolean[total];
        NodoAsignatura[] pila = new NodoAsignatura[total];
        int cima = 0;

        pila[cima] = origen;
        cima++;
        visitado[carrera.indiceDe(origen)] = true;

        while (cima > 0) {
            cima--;
            NodoAsignatura actual = pila[cima];
            int vecinos = haciaAtras ? actual.getNumPrevias() : actual.getNumSiguientes();
            for (int i = 0; i < vecinos; i++) {
                NodoAsignatura vecino = haciaAtras ? actual.getPrevia(i) : actual.getSiguiente(i);
                int indiceVecino = carrera.indiceDe(vecino);
                if (!visitado[indiceVecino]) {
                    visitado[indiceVecino] = true;
                    pila[cima] = vecino;
                    cima++;
                }
            }
        }
        return visitado;
    }

    public void imprimirTodoLoPrevio(String codigo) {
        imprimirAlcanzables(codigo, true, "Antes de ", " pasas por:");
    }

    public void imprimirTodoLoQueDepende(String codigo) {
        imprimirAlcanzables(codigo, false, "De ", " depende:");
    }

    private void imprimirAlcanzables(String codigo, boolean haciaAtras, String prefijo, String sufijo) {
        NodoAsignatura origen = carrera.buscarOAvisar(codigo);
        if (origen == null) {
            return;
        }
        boolean[] visitado = alcanzables(origen, haciaAtras);
        String texto = prefijo + origen.getEtiqueta() + sufijo;
        int cantidad = 0;
        for (int i = 0; i < carrera.getNumAsignaturas(); i++) {
            if (visitado[i] && carrera.getAsignatura(i) != origen) {
                texto = texto + " " + carrera.getAsignatura(i).getEtiqueta();
                cantidad++;
            }
        }
        System.out.println(texto + (cantidad == 0 ? " (nada)" : "  [" + cantidad + "]"));
    }
}