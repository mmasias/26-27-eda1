package entregas;

public class Datafono {
    private final EstadoPago respuestaSimulada;

    public Datafono(EstadoPago respuestaSimulada) {
        this.respuestaSimulada = respuestaSimulada;
    }

    public EstadoPago cobrar(int importe) {
        Pantalla.interno("datáfono", "acerque la tarjeta... cobrando " + Euros.formatear(importe) + " -> " + respuestaSimulada);
        return respuestaSimulada;
    }
}
