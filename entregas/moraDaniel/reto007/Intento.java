public class Intento {

    public static final String ORDINARIA = "ORD";
    public static final String EXTRAORDINARIA = "EXT";
    public static final double NO_PRESENTADO = -1;
    public static final double NOTA_APROBADO = 5.0;

    private final String cursoAcademico;
    private final String convocatoria;
    private final double nota;

    public Intento(String cursoAcademico, String convocatoria, double nota) {
        this.cursoAcademico = cursoAcademico;
        this.convocatoria = convocatoria;
        this.nota = nota;
    }

    public boolean esAprobado() {
        return nota >= NOTA_APROBADO;
    }

    public boolean esNoPresentado() {
        return nota == NO_PRESENTADO;
    }

    public boolean consumeConvocatoria() {
        return !esNoPresentado();
    }

    public String getCursoAcademico() {
        return cursoAcademico;
    }

    public String getConvocatoria() {
        return convocatoria;
    }

    public double getNota() {
        return nota;
    }

    public String describirCalificacion() {
        if (esNoPresentado()) {
            return "NP";
        }
        if (nota < NOTA_APROBADO) {
            return String.format("%.1f SS", nota);
        }
        if (nota < 7) {
            return String.format("%.1f AP", nota);
        }
        if (nota < 9) {
            return String.format("%.1f NT", nota);
        }
        return String.format("%.1f SB", nota);
    }

    @Override
    public String toString() {
        return cursoAcademico + " " + convocatoria + " " + describirCalificacion();
    }
}
