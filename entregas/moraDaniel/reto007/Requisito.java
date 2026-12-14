public class Requisito {

    private final Asignatura previa;
    private final Asignatura posterior;
    private final boolean esObligatorio;

    public Requisito(Asignatura previa, Asignatura posterior, boolean esObligatorio) {
        this.previa = previa;
        this.posterior = posterior;
        this.esObligatorio = esObligatorio;
    }

    public boolean saleDe(Asignatura asignatura) {
        return previa == asignatura;
    }

    public boolean llegaA(Asignatura asignatura) {
        return posterior == asignatura;
    }

    public Asignatura getPrevia() {
        return previa;
    }

    public Asignatura getPosterior() {
        return posterior;
    }

    public boolean esObligatorio() {
        return esObligatorio;
    }

    public String describirTipo() {
        return esObligatorio ? "obligatorio" : "recomendado";
    }
}
