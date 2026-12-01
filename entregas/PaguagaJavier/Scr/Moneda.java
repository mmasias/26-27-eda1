public class Moneda {
    private int valorEnCentimos;

    public Moneda(int valorEnCentimos) {
        this.valorEnCentimos = valorEnCentimos;
    }

    public int obtenerValorEnCentimos() {
        return valorEnCentimos;
    }

    public static boolean esValorValido(int valorEnCentimos) {
        return valorEnCentimos == 5
                || valorEnCentimos == 10
                || valorEnCentimos == 20
                || valorEnCentimos == 50
                || valorEnCentimos == 100
                || valorEnCentimos == 200;
    }

    public static String formatearCentimos(int centimos) {
        int euros = centimos / 100;
        int restoCentimos = centimos % 100;
        if (restoCentimos < 10) {
            return euros + ",0" + restoCentimos + " EUR";
        }
        return euros + "," + restoCentimos + " EUR";
    }
}