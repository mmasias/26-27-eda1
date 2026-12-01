public class Formato {

    public static String formatearEuros(int importeEnCentimos) {
        return (importeEnCentimos / 100) + "," + String.format("%02d", importeEnCentimos % 100) + " €";
    }

    // Vacía una pila de monedas y la escribe. Se usa para lo que cae en la bandeja
    // de devolución.
    public static String formatearMonedas(Pila<Integer> bandejaDevolucion) {
        if (bandejaDevolucion.estaVacia()) {
            return "(nada)";
        }
        String textoMonedas = "";
        while (!bandejaDevolucion.estaVacia()) {
            textoMonedas = textoMonedas + formatearEuros(bandejaDevolucion.desapilar());
            if (!bandejaDevolucion.estaVacia()) {
                textoMonedas = textoMonedas + " + ";
            }
        }
        return textoMonedas;
    }
}