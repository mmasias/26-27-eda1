public class Moneda {
    public static final int[] VALORES = { 200, 100, 50, 20, 10, 5 };

    private int valor;

    public Moneda(int valor) {
        assert esValida(valor);
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return nombre(valor);
    }

    public static String nombre(int valor) {
        if (valor < 100) {
            return valor + "c";
        }
        return valor / 100 + "EUR";
    }

    public static String importe(int centimos) {
        int resto = centimos % 100;
        if (resto < 10) {
            return centimos / 100 + ",0" + resto + " EUR";
        }
        return centimos / 100 + "," + resto + " EUR";
    }

    private static boolean esValida(int valor) {
        for (int i = 0; i < VALORES.length; i++) {
            if (VALORES[i] == valor) {
                return true;
            }
        }
        return false;
    }
}
