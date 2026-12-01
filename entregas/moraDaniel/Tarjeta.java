public class Tarjeta {

    private final int saldoDisponible;
    private final boolean tieneRespuestaATiempo;

    public Tarjeta(int saldoDisponible, boolean tieneRespuestaATiempo) {
        this.saldoDisponible = saldoDisponible;
        this.tieneRespuestaATiempo = tieneRespuestaATiempo;
    }

    public boolean tieneRespuestaATiempo() {
        return tieneRespuestaATiempo;
    }

    public boolean puedeCubrir(int importeEnCentimos) {
        return saldoDisponible >= importeEnCentimos;
    }
}