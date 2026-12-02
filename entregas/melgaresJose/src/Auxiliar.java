public class Auxiliar {

    public static String extraerCampo(String registro, int campoObjetivo) {
        int inicio = 0;
        int campoActual = 0;
        int longitud = registro.length();
        for (int i = 0; i <= longitud; i++) {
            if (i == longitud || registro.charAt(i) == '|') {
                if (campoActual == campoObjetivo) {
                    return registro.substring(inicio, i);
                }
                campoActual++;
                inicio = i + 1;
            }
        }
        return "";
    }

    public static int textoAEntero(String texto) {
        if (texto == null || texto.isEmpty() || texto.length() > 9) {
            return -1;
        }
        int resultado = 0;
        for (int i = 0; i < texto.length(); i++) {
            char caracter = texto.charAt(i);
            if (caracter < '0' || caracter > '9') {
                return -1;
            }
            resultado = resultado * 10 + (caracter - '0');
        }
        return resultado;
    }

    public static String formatearImporte(int centimos) {
        int euros = centimos / 100;
        int resto = centimos % 100;
        if (resto < 10) {
            return euros + ",0" + resto + " EUR";
        }
        return euros + "," + resto + " EUR";
    }

    public static String nombreMoneda(int valorCentimos) {
        if (valorCentimos >= 100) {
            return (valorCentimos / 100) + " EUR";
        }
        return valorCentimos + " centimos";
    }

    public static int buscarIndice(int[] valores, int objetivo) {
        for (int i = 0; i < valores.length; i++) {
            if (valores[i] == objetivo) {
                return i;
            }
        }
        return -1;
    }
}
