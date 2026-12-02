public enum Moneda {
    DOS_EUROS(200, "2 EUR"),
    UN_EURO(100, "1 EUR"),
    CINCUENTA_CENTIMOS(50, "50 c"),
    VEINTE_CENTIMOS(20, "20 c"),
    DIEZ_CENTIMOS(10, "10 c"),
    CINCO_CENTIMOS(5, "5 c");

    private final int valorCentimos;
    private final String etiqueta;

    Moneda(int valorCentimos, String etiqueta) {
        this.valorCentimos = valorCentimos;
        this.etiqueta = etiqueta;
    }

    public int valorCentimos() {
        return valorCentimos;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
