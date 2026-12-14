public class Catalogo {
    private NodoArbol raiz;
    private int tamano;

    public Catalogo() {
        raiz = null;
        tamano = 0;
    }

    public void insertar(Asignatura asignatura) {
        assert buscar(asignatura.getCodigo()) == null : "Código repetido: " + asignatura.getCodigo();
        NodoArbol nuevo = new NodoArbol(asignatura);
        tamano++;
        if (raiz == null) {
            raiz = nuevo;
            return;
        }
        NodoArbol actual = raiz;
        boolean colgado = false;
        while (!colgado) {
            if (nuevo.getClave() < actual.getClave()) {
                if (actual.tieneIzquierdo()) {
                    actual = actual.getIzquierdo();
                } else {
                    actual.colgarIzquierdo(nuevo);
                    colgado = true;
                }
            } else {
                if (actual.tieneDerecho()) {
                    actual = actual.getDerecho();
                } else {
                    actual.colgarDerecho(nuevo);
                    colgado = true;
                }
            }
        }
    }

    // Carga un array YA ORDENADO por código insertando siempre la mediana del
    // tramo pendiente. Si se insertara en orden, el ABB degeneraría en lista.
    // Los tramos pendientes esperan en una Cola: se reparten nivel a nivel.
    public void insertarEquilibrado(Asignatura[] ordenadas) {
        for (int i = 1; i < ordenadas.length; i++) {
            assert ordenadas[i - 1].getCodigo() < ordenadas[i].getCodigo() : "El array debe venir ordenado por código";
        }
        Cola<int[]> tramos = new Cola<>();
        if (ordenadas.length > 0) {
            tramos.encolar(new int[] { 0, ordenadas.length - 1 });
        }
        while (!tramos.estaVacia()) {
            int[] tramo = tramos.desencolar();
            int desde = tramo[0];
            int hasta = tramo[1];
            int mediana = (desde + hasta) / 2;
            insertar(ordenadas[mediana]);
            if (desde <= mediana - 1) {
                tramos.encolar(new int[] { desde, mediana - 1 });
            }
            if (mediana + 1 <= hasta) {
                tramos.encolar(new int[] { mediana + 1, hasta });
            }
        }
    }

    public Asignatura buscar(int codigo) {
        NodoArbol actual = raiz;
        while (actual != null) {
            if (codigo == actual.getClave()) {
                return actual.getAsignatura();
            } else if (codigo < actual.getClave()) {
                actual = actual.getIzquierdo();
            } else {
                actual = actual.getDerecho();
            }
        }
        return null;
    }

    // Altura = número de niveles. Recorrido por niveles con una Cola.
    public int altura() {
        if (raiz == null) {
            return 0;
        }
        Cola<NodoArbol> nivel = new Cola<>();
        nivel.encolar(raiz);
        int altura = 0;
        while (!nivel.estaVacia()) {
            altura++;
            int enEsteNivel = nivel.tamano();
            for (int i = 0; i < enEsteNivel; i++) {
                NodoArbol nodo = nivel.desencolar();
                if (nodo.tieneIzquierdo()) {
                    nivel.encolar(nodo.getIzquierdo());
                }
                if (nodo.tieneDerecho()) {
                    nivel.encolar(nodo.getDerecho());
                }
            }
        }
        return altura;
    }

    // Inorden iterativo con una Pila: devuelve las asignaturas ordenadas por código.
    public Lista<Asignatura> enOrden() {
        Lista<Asignatura> resultado = new Lista<>();
        Pila<NodoArbol> pendientes = new Pila<>();
        NodoArbol actual = raiz;
        while (actual != null || !pendientes.estaVacia()) {
            while (actual != null) {
                pendientes.apilar(actual);
                actual = actual.getIzquierdo();
            }
            actual = pendientes.desapilar();
            resultado.insertarAlFinal(actual.getAsignatura());
            actual = actual.getDerecho();
        }
        return resultado;
    }

    public int tamano() {
        return tamano;
    }
}
