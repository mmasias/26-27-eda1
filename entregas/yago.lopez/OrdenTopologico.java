public class OrdenTopologico {

    private Carrera carrera;

    public OrdenTopologico(Carrera carrera) {
        this.carrera = carrera;
    }

    public NodoAsignatura[] calcular() {
        int total = carrera.getNumAsignaturas();
        int[] previasPendientes = new int[total];
        NodoAsignatura[] cola = new NodoAsignatura[total];
        int frente = 0;
        int fin = 0;

        for (int i = 0; i < total; i++) {
            previasPendientes[i] = carrera.getAsignatura(i).getNumPrevias();
            if (previasPendientes[i] == 0) {
                cola[fin] = carrera.getAsignatura(i);
                fin++;
            }
        }

        while (frente < fin) {
            NodoAsignatura actual = cola[frente];
            frente++;
            for (int i = 0; i < actual.getNumSiguientes(); i++) {
                int indice = carrera.indiceDe(actual.getSiguiente(i));
                previasPendientes[indice]--;
                if (previasPendientes[indice] == 0) {
                    cola[fin] = carrera.getAsignatura(indice);
                    fin++;
                }
            }
        }
        return fin == total ? cola : null;
    }

    public boolean imprimirOrdenParaCursar() {
        NodoAsignatura[] orden = calcular();
        if (orden == null) {
            System.out.println("✗ Hay un ciclo en las conexiones: no existe ningún orden para cursarlo todo");
            return false;
        }
        String texto = "Orden válido para cursarlo todo:";
        for (int i = 0; i < orden.length; i++) {
            texto = texto + " " + orden[i].getEtiqueta();
        }
        System.out.println(texto);
        return true;
    }

    public void imprimirCadenaMasLarga() {
        NodoAsignatura[] orden = calcular();
        if (orden == null) {
            System.out.println("✗ Hay un ciclo: no existe cadena más larga");
            return;
        }
        int total = carrera.getNumAsignaturas();
        int[] longitud = new int[total];
        NodoAsignatura[] predecesor = new NodoAsignatura[total];
        NodoAsignatura ultima = null;

        for (int k = 0; k < orden.length; k++) {
            NodoAsignatura actual = orden[k];
            int indiceActual = carrera.indiceDe(actual);
            longitud[indiceActual] = 1;
            for (int i = 0; i < actual.getNumPrevias(); i++) {
                NodoAsignatura previa = actual.getPrevia(i);
                int candidata = longitud[carrera.indiceDe(previa)] + 1;
                if (candidata > longitud[indiceActual]) {
                    longitud[indiceActual] = candidata;
                    predecesor[indiceActual] = previa;
                }
            }
            if (ultima == null || longitud[indiceActual] > longitud[carrera.indiceDe(ultima)]) {
                ultima = actual;
            }
        }

        NodoAsignatura[] pila = new NodoAsignatura[total];
        int cima = 0;
        NodoAsignatura paso = ultima;
        while (paso != null) {
            pila[cima] = paso;
            cima++;
            paso = predecesor[carrera.indiceDe(paso)];
        }
        String texto = "Cadena más larga (" + cima + " asignaturas):";
        while (cima > 0) {
            cima--;
            texto = texto + " " + pila[cima].getEtiqueta() + "(s" + pila[cima].getSemestre() + ")";
            if (cima > 0) {
                texto = texto + " →";
            }
        }
        System.out.println(texto);
    }
}