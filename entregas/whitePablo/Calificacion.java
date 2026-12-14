public class Calificacion {
    private Asignatura asignatura;
    private double nota;

    public Calificacion(Asignatura asignatura, double nota) {
        assert nota >= 5 && nota <= 10 : "En el expediente solo entran asignaturas superadas";
        this.asignatura = asignatura;
        this.nota = nota;
    }

    public Asignatura getAsignatura() {
        return asignatura;
    }

    public double getNota() {
        return nota;
    }
}
