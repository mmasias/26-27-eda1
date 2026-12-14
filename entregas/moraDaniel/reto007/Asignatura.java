public class Asignatura {

    public static final String OBLIGATORIA = "obligatoria";
    public static final String IDIOMA = "idioma";
    public static final String HUECO_OPTATIVO = "optativa a elegir";
    public static final String OPTATIVA = "optativa";
    public static final String PRACTICUM = "prácticas";
    public static final String TFG = "TFG";

    private static final int MAX_REQUISITOS = 10;

    private final String codigo;
    private final String nombre;
    private final int creditos;
    private final String tipo;
    private final Asignatura huecoOptativo;
    private final Lista<Asignatura> opciones = new Lista<>();
    private final Requisito[] requisitos = new Requisito[MAX_REQUISITOS];
    private int cantidadRequisitos = 0;

    public Asignatura(String codigo, String nombre, int creditos, String tipo) {
        this(codigo, nombre, creditos, tipo, null);
    }

    public Asignatura(String codigo, String nombre, Asignatura huecoOptativo) {
        this(codigo, nombre, huecoOptativo.getCreditos(), OPTATIVA, huecoOptativo);
    }

    private Asignatura(String codigo, String nombre, int creditos, String tipo, Asignatura huecoOptativo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.creditos = creditos;
        this.tipo = tipo;
        this.huecoOptativo = huecoOptativo;
    }

    public void agregarOpcion(Asignatura opcion) {
        assert esHuecoOptativo() : nombre + " no es un hueco optativo";
        opciones.insertar(opcion);
    }

    public void agregarRequisito(Requisito requisito) {
        assert cantidadRequisitos < MAX_REQUISITOS : nombre + " no admite más requisitos";
        requisitos[cantidadRequisitos] = requisito;
        cantidadRequisitos++;
    }

    public boolean esHuecoOptativo() {
        return tipo.equals(HUECO_OPTATIVO);
    }

    public boolean esOpcionOptativa() {
        return huecoOptativo != null;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCreditos() {
        return creditos;
    }

    public String getTipo() {
        return tipo;
    }

    public Asignatura getHuecoOptativo() {
        return huecoOptativo;
    }

    public Lista<Asignatura> getOpciones() {
        return opciones;
    }

    public Requisito getRequisito(int posicion) {
        return requisitos[posicion];
    }

    public int contarRequisitos() {
        return cantidadRequisitos;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
