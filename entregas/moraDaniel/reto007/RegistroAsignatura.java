public class RegistroAsignatura {

    public static final String MATRICULADA = "MATRICULADA";
    public static final String APROBADA = "APROBADA";
    public static final String SUSPENSA = "SUSPENSA";
    public static final String NO_PRESENTADA = "NO PRESENTADA";
    public static final String RECONOCIDA = "RECONOCIDA";
    public static final String AGOTADA = "AGOTADA";
    public static final String SIN_CURSAR = "SIN CURSAR";

    private final Asignatura asignatura;
    private final Lista<Intento> intentos = new Lista<>();
    private String estado = SIN_CURSAR;
    private String estadoAntesDeMatricular = SIN_CURSAR;
    private String cursoAcademicoMatriculado = "";
    private String motivoReconocimiento = "";

    public RegistroAsignatura(Asignatura asignatura) {
        this.asignatura = asignatura;
    }

    public void matricular(String cursoAcademico) {
        estadoAntesDeMatricular = estado;
        estado = MATRICULADA;
        cursoAcademicoMatriculado = cursoAcademico;
    }

    public void anularMatricula() {
        estado = estadoAntesDeMatricular;
        cursoAcademicoMatriculado = "";
    }

    public void reconocer(String motivo) {
        estado = RECONOCIDA;
        motivoReconocimiento = motivo;
    }

    public void registrarIntento(Intento intento, int maximoConvocatorias) {
        intentos.insertar(intento);
        if (intento.esAprobado()) {
            estado = APROBADA;
        } else if (contarConvocatoriasConsumidas() >= maximoConvocatorias) {
            estado = AGOTADA;
        } else if (intento.esNoPresentado()) {
            estado = NO_PRESENTADA;
        } else {
            estado = SUSPENSA;
        }
    }

    public int contarConvocatoriasConsumidas() {
        int consumidas = 0;
        for (int posicion = 0; posicion < intentos.contarElementos(); posicion++) {
            if (intentos.getElemento(posicion).consumeConvocatoria()) {
                consumidas++;
            }
        }
        return consumidas;
    }

    public boolean estaSuperada() {
        return estado.equals(APROBADA) || estado.equals(RECONOCIDA);
    }

    public boolean estaPendienteDeExtraordinaria(String cursoAcademico) {
        if (intentos.estaVacia() || estaSuperada() || estado.equals(AGOTADA)) {
            return false;
        }
        Intento ultimo = getUltimoIntento();
        return ultimo.getCursoAcademico().equals(cursoAcademico) && ultimo.getConvocatoria().equals(Intento.ORDINARIA);
    }

    public boolean estaMatriculadaEn(String cursoAcademico) {
        return estado.equals(MATRICULADA) && cursoAcademicoMatriculado.equals(cursoAcademico);
    }

    public boolean tieneIntentosEn(String cursoAcademico) {
        for (int posicion = 0; posicion < intentos.contarElementos(); posicion++) {
            if (intentos.getElemento(posicion).getCursoAcademico().equals(cursoAcademico)) {
                return true;
            }
        }
        return false;
    }

    public Intento getUltimoIntento() {
        return intentos.getElemento(intentos.contarElementos() - 1);
    }

    public double getNotaFinal() {
        return getUltimoIntento().getNota();
    }

    public Asignatura getAsignatura() {
        return asignatura;
    }

    public String getEstado() {
        return estado;
    }

    public String describir() {
        StringBuilder texto = new StringBuilder();
        texto.append(String.format("%-52s %-13s", asignatura.getNombre(), estado));
        if (estado.equals(RECONOCIDA)) {
            texto.append(" (").append(motivoReconocimiento).append(")");
        }
        for (int posicion = 0; posicion < intentos.contarElementos(); posicion++) {
            texto.append(" | ").append(intentos.getElemento(posicion));
        }
        return texto.toString();
    }
}
