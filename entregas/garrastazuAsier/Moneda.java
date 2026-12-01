package entregas.garrastazuAsier;
public class Moneda {

    private double valor;

    public Moneda(double valor) {
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    public String toString() {
        return String.format("%.2f", valor) + " €";
    }
}