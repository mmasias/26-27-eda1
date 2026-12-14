public enum EstadoAsignatura {
    APROBADA("✓"),
    SUSPENDIDA("✗"),
    CURSANDO("●"),
    PENDIENTE("○");

    private final String simbolo;

    EstadoAsignatura(String simbolo) {
        this.simbolo = simbolo;
    }

    public String getSimbolo() {
        return simbolo;
    }
}