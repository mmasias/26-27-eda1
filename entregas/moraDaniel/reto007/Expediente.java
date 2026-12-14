public class Expediente {

    public static final int MAX_CONVOCATORIAS = 6;
    public static final int MAX_CREDITOS_POR_MATRICULA = 78;
    public static final int MIN_CREDITOS_PRIMER_CURSO = 12;
    public static final int CREDITOS_PARA_PRACTICUM = 120;
    public static final int CREDITOS_PARA_MATRICULAR_TFG = 168;
    public static final int CREDITOS_DEL_GRADO = 240;

    private final Grado grado;
    private final Lista<RegistroAsignatura> registros = new Lista<>();
    private final Lista<Matricula> matriculas = new Lista<>();
    private final Cola<Asignatura> pendientes = new Cola<>();
    private final Lista<String> avisos = new Lista<>();
    private int avisosLeidos = 0;

    public Expediente(Grado grado) {
        this.grado = grado;
    }


    public Matricula abrirMatricula(String cursoAcademico) {
        Matricula matricula = new Matricula(cursoAcademico);
        matriculas.insertar(matricula);
        avisar("== Matrícula " + cursoAcademico + " ==");
        int cantidadPendientes = pendientes.contarElementos();
        for (int vuelta = 0; vuelta < cantidadPendientes; vuelta++) {
            Asignatura pendiente = pendientes.desencolar();
            avisar("  (pendiente) " + pendiente + " entra primero");
            matricular(matricula, pendiente);
        }
        return matricula;
    }

    public boolean matricular(Matricula matricula, Asignatura asignatura) {
        assert asignatura != null : "asignatura que no está en el plan";
        RegistroAsignatura registro = buscarRegistro(asignatura);
        String motivoRechazo = buscarMotivoRechazo(matricula, asignatura, registro);
        if (motivoRechazo != null) {
            avisar("  ✘ " + asignatura + ": " + motivoRechazo);
            return false;
        }
        avisarRequisitosRecomendados(asignatura);
        if (registro == null) {
            registro = new RegistroAsignatura(asignatura);
            registros.insertar(registro);
        }
        registro.matricular(matricula.getCursoAcademico());
        matricula.agregar(asignatura);
        avisar("  ✔ " + asignatura + " (" + matricula.contarCreditos() + " ECTS en la matrícula)");
        return true;
    }

    private String buscarMotivoRechazo(Matricula matricula, Asignatura asignatura, RegistroAsignatura registro) {
        if (registro != null && registro.estaSuperada()) {
            return "ya está superada";
        }
        if (registro != null && registro.getEstado().equals(RegistroAsignatura.AGOTADA)) {
            return "convocatorias agotadas (" + MAX_CONVOCATORIAS + "), no se puede volver a matricular";
        }
        if (matricula.contiene(asignatura)) {
            return "ya está en esta matrícula";
        }
        if (asignatura.esHuecoOptativo()) {
            return "es un hueco: hay que elegir una de sus " + asignatura.getOpciones().contarElementos() + " opciones";
        }
        if (asignatura.esOpcionOptativa()) {
            Asignatura otraOpcion = buscarOpcionQueCubre(matricula, asignatura.getHuecoOptativo());
            if (otraOpcion != null) {
                return asignatura.getHuecoOptativo() + " ya está cubierta por " + otraOpcion;
            }
        }
        String requisitosQueFaltan = describirRequisitosQueFaltan(asignatura, true);
        if (!requisitosQueFaltan.isEmpty()) {
            return "requisito obligatorio sin aprobar: " + requisitosQueFaltan;
        }
        if (asignatura.getTipo().equals(Asignatura.PRACTICUM) && contarCreditosSuperados() < CREDITOS_PARA_PRACTICUM) {
            return "el Practicum pide " + CREDITOS_PARA_PRACTICUM + " ECTS superados y tiene " + contarCreditosSuperados();
        }
        if (asignatura.getTipo().equals(Asignatura.TFG) && contarCreditosSuperados() < CREDITOS_PARA_MATRICULAR_TFG) {
            return "el TFG pide " + CREDITOS_PARA_MATRICULAR_TFG + " ECTS superados y tiene " + contarCreditosSuperados();
        }
        if (matricula.contarCreditos() + asignatura.getCreditos() > MAX_CREDITOS_POR_MATRICULA) {
            return "superaría el máximo de " + MAX_CREDITOS_POR_MATRICULA + " ECTS por matrícula";
        }
        return null;
    }

    private Asignatura buscarOpcionQueCubre(Matricula matricula, Asignatura hueco) {
        for (int posicion = 0; posicion < registros.contarElementos(); posicion++) {
            RegistroAsignatura registro = registros.getElemento(posicion);
            Asignatura otra = registro.getAsignatura();
            boolean mismoHueco = otra.getHuecoOptativo() == hueco;
            if (mismoHueco && (registro.estaSuperada() || matricula.contiene(otra))) {
                return otra;
            }
        }
        return null;
    }

    private String describirRequisitosQueFaltan(Asignatura asignatura, boolean soloObligatorios) {
        StringBuilder faltan = new StringBuilder();
        for (int posicion = 0; posicion < asignatura.contarRequisitos(); posicion++) {
            Requisito requisito = asignatura.getRequisito(posicion);
            boolean esDeEntrada = requisito.llegaA(asignatura);
            boolean cuenta = requisito.esObligatorio() == soloObligatorios;
            if (esDeEntrada && cuenta && !estaSuperada(requisito.getPrevia())) {
                if (faltan.length() > 0) {
                    faltan.append(", ");
                }
                faltan.append(requisito.getPrevia());
            }
        }
        return faltan.toString();
    }

    private void avisarRequisitosRecomendados(Asignatura asignatura) {
        String recomendadasSinAprobar = describirRequisitosQueFaltan(asignatura, false);
        if (!recomendadasSinAprobar.isEmpty()) {
            avisar("  ⚠ " + asignatura + ": se recomienda haber aprobado " + recomendadasSinAprobar);
        }
    }

    public boolean anular(Matricula matricula, Asignatura asignatura) {
        RegistroAsignatura registro = buscarRegistro(asignatura);
        String cursoAcademico = matricula.getCursoAcademico();
        if (registro == null || !matricula.contiene(asignatura)) {
            avisar("  ✘ anular " + asignatura + ": no está en la matrícula " + cursoAcademico);
            return false;
        }
        if (registro.tieneIntentosEn(cursoAcademico)) {
            avisar("  ✘ anular " + asignatura + ": ya se ha examinado en " + cursoAcademico);
            return false;
        }
        matricula.quitar(asignatura);
        registro.anularMatricula();
        avisar("  ↩ " + asignatura + " anulada, vuelve a " + registro.getEstado());
        return true;
    }

    public void reconocer(Asignatura asignatura, String motivo) {
        RegistroAsignatura registro = buscarRegistro(asignatura);
        if (registro == null) {
            registro = new RegistroAsignatura(asignatura);
            registros.insertar(registro);
        }
        registro.reconocer(motivo);
        avisar("  ≈ " + asignatura + " reconocida (" + motivo + ")");
    }


    public boolean calificar(Asignatura asignatura, String convocatoria, double nota) {
        Matricula matricula = getMatriculaActual();
        String cursoAcademico = matricula.getCursoAcademico();
        RegistroAsignatura registro = buscarRegistro(asignatura);
        boolean puedeIrA;
        if (convocatoria.equals(Intento.ORDINARIA)) {
            puedeIrA = registro != null && registro.estaMatriculadaEn(cursoAcademico);
        } else {
            puedeIrA = registro != null && matricula.contiene(asignatura) && registro.estaPendienteDeExtraordinaria(cursoAcademico);
        }
        if (!puedeIrA) {
            avisar("  ✘ " + asignatura + " " + convocatoria + ": no puede presentarse a esa convocatoria");
            return false;
        }
        if (asignatura.getTipo().equals(Asignatura.TFG)) {
            int restoDelGrado = CREDITOS_DEL_GRADO - asignatura.getCreditos();
            if (contarCreditosSuperados() < restoDelGrado) {
                avisar("  ✘ defensa del TFG bloqueada: faltan " + (restoDelGrado - contarCreditosSuperados())
                        + " ECTS del resto del grado (no gasta convocatoria)");
                return false;
            }
        }
        registro.registrarIntento(new Intento(cursoAcademico, convocatoria, nota), MAX_CONVOCATORIAS);
        avisar("  " + asignatura + " " + convocatoria + ": " + registro.getUltimoIntento().describirCalificacion()
                + " -> " + registro.getEstado() + " (" + registro.contarConvocatoriasConsumidas() + "/" + MAX_CONVOCATORIAS + " convocatorias)");
        if (registro.getEstado().equals(RegistroAsignatura.AGOTADA)) {
            avisar("  ⛔ PERMANENCIA: " + asignatura + " ha agotado las convocatorias. No puede continuar el grado sin una convocatoria de gracia.");
        } else if (convocatoria.equals(Intento.EXTRAORDINARIA) && !registro.estaSuperada()) {
            pendientes.encolar(asignatura);
            avisar("  → " + asignatura + " pasa a la cola de pendientes");
        }
        return true;
    }

    public boolean comprobarPermanenciaPrimerCurso() {
        Matricula primera = matriculas.getElemento(0);
        int superadosEnPrimerCurso = 0;
        Lista<Asignatura> asignaturasPrimerCurso = primera.getAsignaturas();
        for (int posicion = 0; posicion < asignaturasPrimerCurso.contarElementos(); posicion++) {
            Asignatura asignatura = asignaturasPrimerCurso.getElemento(posicion);
            if (estaSuperada(asignatura)) {
                superadosEnPrimerCurso = superadosEnPrimerCurso + asignatura.getCreditos();
            }
        }
        boolean cumple = superadosEnPrimerCurso >= MIN_CREDITOS_PRIMER_CURSO;
        if (cumple) {
            avisar("  Permanencia de primer curso: cumple (" + superadosEnPrimerCurso + " ECTS superados)");
        } else {
            avisar("  ⛔ PERMANENCIA: en su primer año solo superó " + superadosEnPrimerCurso
                    + " ECTS (mínimo " + MIN_CREDITOS_PRIMER_CURSO + "). No puede seguir en el grado.");
        }
        return cumple;
    }


    public boolean estaSuperada(Asignatura asignatura) {
        RegistroAsignatura registro = buscarRegistro(asignatura);
        return registro != null && registro.estaSuperada();
    }

    public boolean estaPorCalificar(Asignatura asignatura) {
        RegistroAsignatura registro = buscarRegistro(asignatura);
        return registro != null && registro.estaMatriculadaEn(getMatriculaActual().getCursoAcademico());
    }

    public boolean estaTitulado() {
        return contarCreditosSuperados() >= CREDITOS_DEL_GRADO;
    }

    public int contarCreditosSuperados() {
        int creditos = 0;
        for (int posicion = 0; posicion < registros.contarElementos(); posicion++) {
            RegistroAsignatura registro = registros.getElemento(posicion);
            if (registro.estaSuperada()) {
                creditos = creditos + registro.getAsignatura().getCreditos();
            }
        }
        return creditos;
    }

    public double calcularNotaMedia() {
        double sumaPonderada = 0;
        int creditosConNota = 0;
        for (int posicion = 0; posicion < registros.contarElementos(); posicion++) {
            RegistroAsignatura registro = registros.getElemento(posicion);
            if (registro.getEstado().equals(RegistroAsignatura.APROBADA)) {
                int creditos = registro.getAsignatura().getCreditos();
                sumaPonderada = sumaPonderada + registro.getNotaFinal() * creditos;
                creditosConNota = creditosConNota + creditos;
            }
        }
        return creditosConNota == 0 ? 0 : sumaPonderada / creditosConNota;
    }

    public String getMarca(Asignatura asignatura) {
        RegistroAsignatura registro = buscarRegistro(asignatura);
        if (registro == null) {
            return "·";
        }
        switch (registro.getEstado()) {
            case RegistroAsignatura.APROBADA:
                return "✔";
            case RegistroAsignatura.RECONOCIDA:
                return "≈";
            case RegistroAsignatura.MATRICULADA:
                return "◐";
            case RegistroAsignatura.AGOTADA:
                return "⛔";
            default:
                return "✘";
        }
    }

    public String describirPendientes() {
        StringBuilder texto = new StringBuilder("[");
        int cantidad = pendientes.contarElementos();
        for (int vuelta = 0; vuelta < cantidad; vuelta++) {
            Asignatura asignatura = pendientes.desencolar();
            texto.append(vuelta == 0 ? "" : " <- ").append(asignatura);
            pendientes.encolar(asignatura);
        }
        return texto.append("]  (sale primero la de la izquierda)").toString();
    }

    public String describir() {
        StringBuilder texto = new StringBuilder();
        for (int posicion = 0; posicion < registros.contarElementos(); posicion++) {
            texto.append("  ").append(registros.getElemento(posicion).describir()).append("\n");
        }
        texto.append(String.format("  Créditos superados: %d / %d · Nota media: %.2f · Matrículas: %d%n",
                contarCreditosSuperados(), CREDITOS_DEL_GRADO, calcularNotaMedia(), matriculas.contarElementos()));
        texto.append("  Pendientes: ").append(describirPendientes()).append("\n");
        return texto.toString();
    }

    public Matricula getMatriculaActual() {
        return matriculas.getElemento(matriculas.contarElementos() - 1);
    }

    public Grado getGrado() {
        return grado;
    }

    private RegistroAsignatura buscarRegistro(Asignatura asignatura) {
        for (int posicion = 0; posicion < registros.contarElementos(); posicion++) {
            if (registros.getElemento(posicion).getAsignatura() == asignatura) {
                return registros.getElemento(posicion);
            }
        }
        return null;
    }

    private void avisar(String aviso) {
        avisos.insertar(aviso);
    }

    public String sacarAvisosNuevos() {
        StringBuilder texto = new StringBuilder();
        for (int posicion = avisosLeidos; posicion < avisos.contarElementos(); posicion++) {
            texto.append(avisos.getElemento(posicion)).append("\n");
        }
        avisosLeidos = avisos.contarElementos();
        return texto.toString();
    }
}
