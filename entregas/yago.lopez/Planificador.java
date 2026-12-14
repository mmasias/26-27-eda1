public class Planificador {

    private Carrera carrera;
    private Expediente expediente;
    private Recorridos recorridos;

    public Planificador(Carrera carrera, Expediente expediente) {
        this.carrera = carrera;
        this.expediente = expediente;
        this.recorridos = new Recorridos(carrera);
    }

    public void comprobarCalendario() {
        boolean todoBien = true;
        for (int i = 0; i < carrera.getNumAsignaturas(); i++) {
            NodoAsignatura actual = carrera.getAsignatura(i);
            for (int j = 0; j < actual.getNumPrevias(); j++) {
                NodoAsignatura previa = actual.getPrevia(j);
                if (previa.getSemestre() >= actual.getSemestre()) {
                    System.out.println("⚠ Cursas " + actual.getEtiqueta() + " (sem " + actual.getSemestre()
                            + ") antes de aprobar " + previa.getEtiqueta() + " (sem " + previa.getSemestre() + ")");
                    todoBien = false;
                }
            }
        }
        if (todoBien) {
            System.out.println("Todas las conexiones respetan el orden de semestres");
        }
    }

    public void imprimirSiguienteMatricula() {
        int semestre = expediente.getSemestreActual() + 1;
        System.out.println("Semestre " + semestre + ":");
        int ects = 0;
        for (int i = 0; i < carrera.getNumAsignaturas(); i++) {
            NodoAsignatura actual = carrera.getAsignatura(i);
            if (actual.getSemestre() != semestre || actual.getEstado() != EstadoAsignatura.PENDIENTE || actual.esOptativa()) {
                continue;
            }
            ects = ects + actual.getEcts();
            System.out.println("  " + revisarPrevias(actual));
        }
        System.out.println("  Total: " + ects + " ECTS");
    }

    private String revisarPrevias(NodoAsignatura asignatura) {
        String problemas = "";
        boolean bloqueada = false;
        for (int j = 0; j < asignatura.getNumPrevias(); j++) {
            NodoAsignatura previa = asignatura.getPrevia(j);
            if (previa == asignatura.getIntentoAnterior()) {
                continue;
            }
            if (previa.getEstado() == EstadoAsignatura.CURSANDO) {
                problemas = problemas + " " + previa.getEtiqueta() + " (la cursas ahora)";
            } else if (previa.getEstado() != EstadoAsignatura.APROBADA) {
                problemas = problemas + " " + previa.getEtiqueta() + " (" + previa.getEstado().name().toLowerCase() + ")";
                bloqueada = true;
            }
        }
        String icono = problemas.isEmpty() ? "✓" : (bloqueada ? "✗" : "⚠");
        String detalle = problemas.isEmpty() ? "" : "  depende de:" + problemas;
        return icono + " " + asignatura.getEtiqueta() + " · " + asignatura.getNombre() + detalle;
    }

    public void imprimirImpactoDeSuspender(String codigo) {
        NodoAsignatura nodo = carrera.buscarOAvisar(codigo);
        if (nodo == null) {
            return;
        }
        if (nodo.getEstado() == EstadoAsignatura.APROBADA) {
            System.out.println(nodo.getEtiqueta() + " ya está aprobada");
            return;
        }
        int semestreRepeticion = nodo.getSemestre() + 2;
        System.out.println("Si suspendes " + nodo.getEtiqueta() + ", la repites en el semestre " + semestreRepeticion + ".");
        String afectadas = "";
        for (int i = 0; i < nodo.getNumSiguientes(); i++) {
            NodoAsignatura siguiente = nodo.getSiguiente(i);
            if (siguiente.getSemestre() <= semestreRepeticion) {
                afectadas = afectadas + " " + siguiente.getEtiqueta() + "(s" + siguiente.getSemestre() + ")";
            }
        }
        System.out.println("  Cursarías sin aprobarla:" + (afectadas.isEmpty() ? " nada" : afectadas));
        recorridos.imprimirTodoLoQueDepende(codigo);
    }
}