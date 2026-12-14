class NodoArbol {
    private Asignatura asignatura;
    private NodoArbol izquierdo;
    private NodoArbol derecho;

    NodoArbol(Asignatura asignatura) {
        this.asignatura = asignatura;
        this.izquierdo = null;
        this.derecho = null;
    }

    Asignatura getAsignatura() {
        return asignatura;
    }

    int getClave() {
        return asignatura.getCodigo();
    }

    NodoArbol getIzquierdo() {
        return izquierdo;
    }

    NodoArbol getDerecho() {
        return derecho;
    }

    boolean tieneIzquierdo() {
        return izquierdo != null;
    }

    boolean tieneDerecho() {
        return derecho != null;
    }

    void colgarIzquierdo(NodoArbol hijo) {
        assert hijo != null : "El hijo izquierdo no puede ser null";
        assert izquierdo == null : "Ya existe un hijo izquierdo";
        izquierdo = hijo;
    }

    void colgarDerecho(NodoArbol hijo) {
        assert hijo != null : "El hijo derecho no puede ser null";
        assert derecho == null : "Ya existe un hijo derecho";
        derecho = hijo;
    }
}
