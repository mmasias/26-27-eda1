package entregas;

public class Moneda {
    private final int valor;

    public Moneda(int valor) {
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return valor >= 100 ? (valor / 100) + "€" : valor + "c";
    }
}