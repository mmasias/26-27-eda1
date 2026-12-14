public class Expediente {
    private static final int ECTS_GRADO = 240;
    private static final int ECTS_CURSO = 60;

    private Carrera carrera;
    private int semestreActual;

    public Expediente(Carrera carrera) {
        this.carrera = carrera;
        this.semestreActual = 0;
    }

    public void establecerSemestreActual(int semestre) {
        semestreActual = semestre;
        for (int i = 0; i < carrera.getNumAsignaturas(); i++) {
            NodoAsignatura actual = carrera.getAsignatura(i);
            if (actual.estaSuspendida()) {
                actual.setEstado(EstadoAsignatura.SUSPENDIDA);
            } else if (actual.getSemestre() < semestre) {
                actual.setEstado(EstadoAsignatura.APROBADA);
            } else if (actual.getSemestre() == semestre) {
                actual.setEstado(EstadoAsignatura.CURSANDO);
            } else {
                actual.setEstado(EstadoAsignatura.PENDIENTE);
            }
        }
    }

    public boolean marcar(String codigo, EstadoAsignatura estado) {
        NodoAsignatura nodo = carrera.buscar(codigo);
        if (nodo == null) {
            System.out.println("✗ No se marca " + codigo + ": no existe");
            return false;
        }
        nodo.setEstado(estado);
        return true;
    }

    public int getSemestreActual() {
        return semestreActual;
    }

    public int ectsEnEstado(EstadoAsignatura estado, int curso) {
        int total = 0;
        for (int i = 0; i < carrera.getNumAsignaturas(); i++) {
            NodoAsignatura actual = carrera.getAsignatura(i);
            boolean delCurso = curso == 0 || cursoDelPlan(actual) == curso;
            if (actual.getEstado() == estado && delCurso) {
                total = total + actual.getEcts();
            }
        }
        return total;
    }

    private int cursoDelPlan(NodoAsignatura nodo) {
        NodoAsignatura original = nodo;
        while (original.getIntentoAnterior() != null) {
            original = original.getIntentoAnterior();
        }
        return original.getCurso();
    }

    public void imprimirProgreso() {
        int aprobados = ectsEnEstado(EstadoAsignatura.APROBADA, 0);
        int cursando = ectsEnEstado(EstadoAsignatura.CURSANDO, 0);
        System.out.println("Aprobados: " + aprobados + " / " + ECTS_GRADO + " ECTS (" + (aprobados * 100 / ECTS_GRADO) + "%)");
        System.out.println("Cursando ahora: " + cursando + " ECTS");
        System.out.println("Pendientes: " + (ECTS_GRADO - aprobados - cursando) + " ECTS");
        for (int curso = 1; curso <= 4; curso++) {
            int aprobadosCurso = ectsEnEstado(EstadoAsignatura.APROBADA, curso);
            System.out.println("  " + curso + "º curso " + barra(aprobadosCurso, ECTS_CURSO) + " " + aprobadosCurso + "/" + ECTS_CURSO);
        }
        System.out.println("ECTS cursados de más por repetir: " + carrera.ectsRepetidos());
    }

    private String barra(int valor, int maximo) {
        final int ANCHO = 20;
        int llenos = valor * ANCHO / maximo;
        String barra = "[";
        for (int i = 0; i < ANCHO; i++) {
            barra = barra + (i < llenos ? "█" : "·");
        }
        return barra + "]";
    }
}