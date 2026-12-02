package entregas;

public class Euros {
    private Euros() {
    }

    public static String formatear(int centimos) {
        int euros = centimos / 100;
        int resto = centimos % 100;
        return euros + "," + (resto < 10 ? "0" : "") + resto + " €";
    }
}