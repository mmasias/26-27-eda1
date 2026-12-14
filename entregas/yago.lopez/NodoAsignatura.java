public class NodoAsignatura {
    private static final int MAX_CONEXIONES = 10;

    private String codigo;
    private String nombre;
    private int curso;
    private int semestre;
    private int ects;
    private String tipo;
    private String grupoOptativa;
    private int intento;
    private EstadoAsignatura estado;

    private NodoAsignatura[] siguientes;
    private int numSiguientes;
    private NodoAsignatura[] previas;
    private int numPrevias;

    private NodoAsignatura intentoAnterior;
    private NodoAsignatura intentoSiguiente;

    public NodoAsignatura(String codigo, String nombre, int semestre, int ects, String tipo, String grupoOptativa, int intento) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.semestre = semestre;
        this.curso = (semestre + 1) / 2;
        this.ects = ects;
        this.tipo = tipo;
        this.grupoOptativa = grupoOptativa;
        this.intento = intento;
        this.estado = EstadoAsignatura.PENDIENTE;
        this.siguientes = new NodoAsignatura[MAX_CONEXIONES];
        this.numSiguientes = 0;
        this.previas = new NodoAsignatura[MAX_CONEXIONES];
        this.numPrevias = 0;
        this.intentoAnterior = null;
        this.intentoSiguiente = null;
    }

    public NodoAsignatura crearRepeticion() {
        NodoAsignatura repeticion = new NodoAsignatura(codigo, nombre, semestre + 2, ects, tipo, grupoOptativa, intento + 1);
        repeticion.intentoAnterior = this;
        this.intentoSiguiente = repeticion;
        this.estado = EstadoAsignatura.SUSPENDIDA;
        return repeticion;
    }

    public boolean puedeAñadirSiguiente() {
        return numSiguientes < MAX_CONEXIONES;
    }

    public boolean puedeAñadirPrevia() {
        return numPrevias < MAX_CONEXIONES;
    }

    public void añadirSiguiente(NodoAsignatura siguiente) {
        assert puedeAñadirSiguiente() : "Demasiadas conexiones en " + codigo;
        siguientes[numSiguientes] = siguiente;
        numSiguientes++;
    }

    public void añadirPrevia(NodoAsignatura previa) {
        assert puedeAñadirPrevia() : "Demasiadas previas en " + codigo;
        previas[numPrevias] = previa;
        numPrevias++;
    }

    public boolean tieneSiguiente(NodoAsignatura nodo) {
        for (int i = 0; i < numSiguientes; i++) {
            if (siguientes[i] == nodo) {
                return true;
            }
        }
        return false;
    }

    public void cambiarPrevia(NodoAsignatura vieja, NodoAsignatura nueva) {
        for (int i = 0; i < numPrevias; i++) {
            if (previas[i] == vieja) {
                previas[i] = nueva;
            }
        }
    }

    public void vaciarSiguientes() {
        for (int i = 0; i < numSiguientes; i++) {
            siguientes[i] = null;
        }
        numSiguientes = 0;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCurso() {
        return curso;
    }

    public int getSemestre() {
        return semestre;
    }

    public int getEcts() {
        return ects;
    }

    public String getTipo() {
        return tipo;
    }

    public String getGrupoOptativa() {
        return grupoOptativa;
    }

    public boolean esOptativa() {
        return grupoOptativa != null;
    }

    public int getIntento() {
        return intento;
    }

    public EstadoAsignatura getEstado() {
        return estado;
    }

    public void setEstado(EstadoAsignatura estado) {
        this.estado = estado;
    }

    public boolean esRepeticion() {
        return intentoAnterior != null;
    }

    public boolean estaSuspendida() {
        return intentoSiguiente != null;
    }

    public NodoAsignatura getIntentoAnterior() {
        return intentoAnterior;
    }

    public NodoAsignatura getIntentoSiguiente() {
        return intentoSiguiente;
    }

    public NodoAsignatura getSiguiente(int i) {
        return siguientes[i];
    }

    public int getNumSiguientes() {
        return numSiguientes;
    }

    public NodoAsignatura getPrevia(int i) {
        return previas[i];
    }

    public int getNumPrevias() {
        return numPrevias;
    }

    public String getEtiqueta() {
        return intento == 1 ? codigo : codigo + "(" + intento + "º)";
    }

    public String getDetalleIntento() {
        if (estaSuspendida()) {
            return "  → se repite en el semestre " + intentoSiguiente.getSemestre();
        }
        if (esRepeticion()) {
            return "  ↻ " + intento + "º intento";
        }
        return "";
    }

    @Override
    public String toString() {
        return estado.getSimbolo() + " [" + getEtiqueta() + "] " + nombre;
    }
}