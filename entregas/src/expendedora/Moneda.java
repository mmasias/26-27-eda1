package expendedora;

public class Moneda {
    private final int valorCentimos;

    public Moneda(int valorCentimos) {
        if (!esDenominacionValida(valorCentimos)) {
            throw new IllegalArgumentException("Denominación no admitida: " + valorCentimos);
        }
        this.valorCentimos = valorCentimos;
    }

    public int getValorCentimos() {
        return valorCentimos;
    }

    public static boolean esDenominacionValida(int valor) {
        return valor == 5 || valor == 10 || valor == 20
                || valor == 50 || valor == 100 || valor == 200;
    }

    @Override
    public String toString() {
        if (valorCentimos >= 100) {
            return String.format("%.2f €", valorCentimos / 100.0);
        }
        return valorCentimos + " céntimos";
    }
}
