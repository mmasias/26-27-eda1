package entregas;

public class Pantalla {
    private Pantalla() {
    }

    public static void mensaje(String texto) {
        System.out.println("   > " + texto);
    }

    public static void interno(String origen, String texto) {
        System.out.println("   [" + origen + "] " + texto);
    }

    public static void titulo(String texto) {
        System.out.println();
        System.out.println("=== " + texto + " ===");
    }
}